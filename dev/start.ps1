# Run from repository root. Use a local Docker Desktop Linux engine only.
$ErrorActionPreference = 'Stop'
if ($env:FHM_LOCAL_ACCEPT_EULA -ne 'Y') { throw 'Review SQL Server Developer terms and set FHM_LOCAL_ACCEPT_EULA=Y if accepted.' }
if (!(Test-Path Volytica/target/Volytica-0.0.1.war -PathType Leaf)) { throw 'Build the WAR first.' }
$endpoint = docker context inspect --format '{{.Endpoints.docker.Host}}'
if ($LASTEXITCODE -or $env:DOCKER_HOST -or $endpoint -notmatch '^npipe://') { throw 'Select a local Windows named pipe Docker engine.' }

function Invoke-LocalCompose {
    docker compose -p firehouse-dev -f compose.yaml @args
    if ($LASTEXITCODE) { throw 'Compose operation failed.' }
}
function New-LocalPassword {
    $bytes = New-Object byte[] 24
    $rng = [Security.Cryptography.RandomNumberGenerator]::Create()
    try { $rng.GetBytes($bytes) } finally { $rng.Dispose() }
    return [Convert]::ToBase64String($bytes) + 'aA1!'
}

$env:FHM_LOCAL_ADMIN = New-LocalPassword
$env:FHM_LOCAL_APP = New-LocalPassword
try {
    if ($args[0] -eq 'down') {
        Invoke-LocalCompose down
        return
    }
    if (Invoke-LocalCompose ps -aq) { throw 'Existing sandbox found. Use down only if its data can be discarded.' }
    Invoke-LocalCompose up -d --wait db
    @"
CREATE DATABASE FirehouseDev
GO
CREATE LOGIN fhm_local WITH PASSWORD = '$env:FHM_LOCAL_APP'
GO
USE FirehouseDev
GO
CREATE USER fhm_local FOR LOGIN fhm_local
GRANT EXECUTE ON SCHEMA::dbo TO fhm_local
GRANT SELECT ON SCHEMA::dbo TO fhm_local
GO
"@ | docker compose -p firehouse-dev -f compose.yaml exec -T db sh -c 'SQLCMDPASSWORD="$MSSQL_SA_PASSWORD" /opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -C -b'
    if ($LASTEXITCODE) { throw 'Local database initialization failed.' }
    Invoke-LocalCompose up -d --no-deps web
} finally {
    Remove-Item Env:FHM_LOCAL_ADMIN,Env:FHM_LOCAL_APP
}
