# Run with Windows PowerShell 5.1 or PowerShell 7 on Windows. Uses the local default SQL instance only.
[CmdletBinding()]
param(
    [string]$TomcatHome,
    [string]$JavaHome,
    [switch]$Populated,
    [switch]$SmokeTest
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
Add-Type -AssemblyName System.Net.Http
$OutputEncoding = [Text.UTF8Encoding]::new($false)
$database = 'FirehouseManager_Dev'
$seed = 'seed-local-login.sql'
$label = 'Local development'
if ($Populated) {
    $database = 'FirehouseManager_DevData'
    $seed = 'seed-populated-login.sql'
    $label = 'Local development - REAL DATA'
    Write-Warning 'Unmasked local data. Keep this session private. Do not share screenshots or exports.'
}
$target = Join-Path $PSScriptRoot '../Volytica/target'
$tools = Join-Path $PSScriptRoot '../../tmp'
if (!$JavaHome) { $JavaHome = Join-Path $tools 'jdk1.8.0_514' }
if (!$TomcatHome) { $TomcatHome = Join-Path $tools 'apache-tomcat-8.5.100' }
$homeDir = (Resolve-Path $TomcatHome).Path
$java = (Resolve-Path "$JavaHome/bin/java.exe").Path
$war = (Resolve-Path "$target/Volytica-0.0.1.war").Path
$provider = 'com/volytica/security/LocalLoginProvider.class'
$base = Join-Path $target ('local-' + [guid]::NewGuid().ToString('N'))
$web = "$base/webapps/Volytica"
$origin = 'http://127.0.0.1:18081/Volytica'
if ([Net.NetworkInformation.IPGlobalProperties]::GetIPGlobalProperties().GetActiveTcpListeners().Port -contains 18081) {
    throw 'Port 18081 is already in use.'
}
foreach ($dir in 'logs','work','temp','conf','webapps') {
    New-Item -ItemType Directory -Path "$base/$dir" -Force | Out-Null
}
Copy-Item "$homeDir/conf/*.properties","$homeDir/conf/web.xml","$homeDir/conf/context.xml" "$base/conf"
Copy-Item "$PSScriptRoot/server-local.xml" "$base/conf/server.xml"
[IO.Compression.ZipFile]::ExtractToDirectory($war, $web)
if (Test-Path "$web/WEB-INF/classes/$provider") { throw 'Local provider found in normal WAR.' }
Copy-Item "$target/test-classes/$provider" "$web/WEB-INF/classes/$provider"
$jsp = "$web/WEB-INF/views/customLogin.jsp"
$page = (Get-Content $jsp -Raw).Replace('>Login</div>', ">$label &middot; developer</div>")
$page.Replace('<head>', '<head><meta http-equiv="Content-Security-Policy" content="script-src &apos;none&apos;; form-action &apos;self&apos;">') | Set-Content $jsp -Encoding utf8

if ($SmokeTest) {
    $password = [guid]::NewGuid().ToString('N')
} else {
    while ($true) {
        $inputSecret = Read-Host 'Choose a temporary password for developer (12+ characters, up to 72 UTF-8 bytes)' -AsSecureString
        try { $password = [Net.NetworkCredential]::new('', $inputSecret).Password }
        finally { $inputSecret.Dispose() }
        if ($password.Length -lt 12 -or [string]::IsNullOrWhiteSpace($password)) {
            Write-Warning 'Please enter at least 12 characters. Try a phrase of several words.'
        } elseif ([Text.Encoding]::UTF8.GetByteCount($password) -gt 72) {
            Write-Warning 'That password exceeds 72 UTF-8 bytes. Try a shorter phrase.'
        } else {
            break
        }
    }
}
$hash = $password | & $java -cp "$target/test-classes;$web/WEB-INF/lib/*;$web/WEB-INF/classes" com.volytica.security.LocalLoginProvider
if ($LASTEXITCODE -or $hash -notmatch '^\$2a\$12\$') { throw 'Password setup failed.' }
if (!$SmokeTest) { $password = $null }

function Invoke-SandboxSql([string]$query) {
    $query | sqlcmd -S 'lpc:.' -E -C -b -x -l 5 -d $database
    if ($LASTEXITCODE) { throw 'Sandbox operation failed.' }
}
$login = 'fhm_tmp_' + [guid]::NewGuid().ToString('N')
$random = [byte[]]::new(30)
$rng = [Security.Cryptography.RandomNumberGenerator]::Create()
try { $rng.GetBytes($random) } finally { $rng.Dispose() }
$dbSecret = [Convert]::ToBase64String($random) + 'aA2!'
$jdbc = "jdbc:sqlserver://127.0.0.1:1433;databaseName=$database;encrypt=true;trustServerCertificate=true"
$start = [Diagnostics.ProcessStartInfo]::new($java)
$start.UseShellExecute = $false
$start.CreateNoWindow = $true
$start.WorkingDirectory = $base
$javaArgs = @("-Dcatalina.home=$homeDir","-Dcatalina.base=$base","-Djava.io.tmpdir=$base/temp",
    '-Dspring.profiles.active=local-login','-cp',"$homeDir/bin/bootstrap.jar;$homeDir/bin/tomcat-juli.jar",
    'org.apache.catalina.startup.Bootstrap','start')
$start.Arguments = ($javaArgs | ForEach-Object { '"' + $_ + '"' }) -join ' '
$start.EnvironmentVariables['FHM_LOCAL_HASH'] = $hash
$start.EnvironmentVariables['FHM_DB_USER'] = $login
$start.EnvironmentVariables['FHM_DB_PASSWORD'] = $dbSecret
$start.EnvironmentVariables['FHM_DB_URL'] = $jdbc
$start.EnvironmentVariables['FHM_REPORT_DB_URL'] = $jdbc

Invoke-SandboxSql (Get-Content "$PSScriptRoot/$seed" -Raw)
Invoke-SandboxSql @"
SET XACT_ABORT ON;
BEGIN TRAN;
IF DB_NAME() <> '$database' OR EXISTS (
 SELECT 1 FROM sys.sql_expression_dependencies WHERE referenced_server_name IS NOT NULL OR referenced_database_name IS NOT NULL
) THROW 50010, 'Unsafe sandbox', 1;
CREATE LOGIN [$login] WITH PASSWORD='$dbSecret', DEFAULT_DATABASE=[$database];
CREATE USER [$login] FOR LOGIN [$login];
GRANT EXECUTE ON dbo.usp_Login_Statistics TO [$login];
GRANT EXECUTE ON dbo.usp_User_GetUserDetails TO [$login];
GRANT EXECUTE ON dbo.usp_User_GetUserPermissions TO [$login];
GRANT EXECUTE ON dbo.usp_User_SaveUser TO [$login];
DECLARE @grants nvarchar(max)='';
SELECT @grants += 'GRANT EXECUTE ON dbo.'+QUOTENAME(name)+' TO [$login];'
FROM sys.procedures WHERE schema_id=SCHEMA_ID('dbo') AND name LIKE 'usp[_]%[_]Get%';
EXEC sys.sp_executesql @grants;
COMMIT;
"@
$server = $null
try {
    $server = [Diagnostics.Process]::Start($start)
    Write-Host "Starting $origin/UserLogin as developer. Press Ctrl+C here to stop."
    if (!$SmokeTest) {
        $probe = [Net.Http.HttpClientHandler]::new()
        $probe.UseProxy = $false
        $probe.AllowAutoRedirect = $false
        $client = [Net.Http.HttpClient]::new($probe)
        try {
            while (!$server.WaitForExit(1000)) {
                try { $html = $client.GetStringAsync("$origin/UserLogin").GetAwaiter().GetResult() }
                catch { continue }
                if ($html -match 'LOGIN_PAGE_IDENTIFIER') {
                    Write-Host "Ready! Open $origin/UserLogin and sign in as developer. Keep this window open." -ForegroundColor Green
                    while (!$server.WaitForExit(1000)) {}
                }
            }
            throw 'Tomcat stopped. Check the startup messages above.'
        } finally { $client.Dispose() }
    }
    $client = [Net.Http.HttpClientHandler]::new()
    $client.AllowAutoRedirect = $false
    $client.UseProxy = $false
    $http = [Net.Http.HttpClient]::new($client)
    function Get-LocalPage($path) { $http.GetAsync("$origin/$path").GetAwaiter().GetResult() }
    function Submit-LocalLogin($value) {
        $form = [Net.Http.StringContent]::new("username=developer&password=$value",[Text.Encoding]::UTF8,'application/x-www-form-urlencoded')
        $http.PostAsync("$origin/AuthenticateUser",$form).GetAwaiter().GetResult()
    }
    for ($i=0; $i -lt 60; $i++) {
        if ($server.HasExited) { throw 'Tomcat stopped.' }
        Start-Sleep -Seconds 1
        try { $page = Get-LocalPage 'UserLogin' } catch { continue }
        if ($page.IsSuccessStatusCode -or [int]$page.StatusCode -eq 500) { break }
    }
    if ($page.Content.ReadAsStringAsync().Result -notmatch 'Local development') { throw 'Login JSP failed.' }
    if ((Get-LocalPage 'GetSessionAttr').StatusCode -ne 302) { throw 'Session endpoint was public.' }
    if ((Submit-LocalLogin ($password+'x')).Headers.Location -notmatch 'error=1') { throw 'Invalid login check failed.' }
    if ((Submit-LocalLogin $password).StatusCode -ne 302) { throw 'Login failed.' }
    if ((Get-LocalPage 'GetSessionAttr').Content.ReadAsStringAsync().Result -ne 'developer') { throw 'Missing developer session.' }
    if ((Get-LocalPage '').Content.ReadAsStringAsync().Result -notmatch 'href="Activity"') { throw 'Home role check failed.' }
    $null = Get-LocalPage 'logout'
    if ((Get-LocalPage 'GetSessionAttr').StatusCode -ne 302) { throw 'Logout failed.' }
    Write-Host 'Local login smoke test passed.'
} finally {
    if ($server -and !$server.HasExited) { $server.Kill(); $server.WaitForExit() }
    Invoke-SandboxSql "DROP USER [$login]; DROP LOGIN [$login];"
}
