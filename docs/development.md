# Development and operations

## Baseline

The development baseline at 153d044 contains one Maven WAR, 161 Java sources, 42 JSPs and seven Jasper report templates with compiled counterparts. Eclipse targets Tomcat 8.5.73. The original Java 8 build had no tests.

- web.xml maps DispatcherServlet to /, loads WEB-INF/spring-config.xml, sets a 20 minute session timeout and stages multipart uploads at /tmp. Provide a writable temporary location. Spring scans com.volytica and com.fhm. JSTL views resolve under WEB-INF/views. Shared tags, JS, CSS and external browser assets support the JSPs.
- Activity handles incidents, staff assignments, exports and PDF reports. EMS includes intercept imports and invoicing. Fundraising covers donors, campaigns, mailing and donations. Staff manages personnel and status. Settings manages lookups, assignments and activity types. Default, login and error controllers handle shared navigation and session concerns.
- Spring MVC, transactions, JDBC, ORM and Security use 5.2.1.RELEASE. Hibernate 5.4.2.Final uses SQLServer2008Dialect, a DriverManagerDataSource and HibernateTransactionManager. The Microsoft driver is 7.3.0.jre8-preview. DAOs map native procedure results to Java classes. Hibernate does not initialize the schema. See [database prerequisites](database.md).
- SecurityWebApplicationInitializer registers Spring Security. GET /UserLogin calls usp_Login_Statistics. POST /AuthenticateUser uses the AD provider and submitted credentials. The custom mapper looks up users and station permissions in SQL. The success handler calls saveUser and stores username, userId, defaultStation and currentStation in session. Even a login can write data.
- JasperReports 6.20.0 compiles JRXML from files and uses a separate JDBC URL with shared SQL credentials. Explode the WAR for file access. Check subreport paths, the Windows archive location in ActivityController and fixed IDs in IncidentDetail_Roles.jrxml before exercising reports. POI 5.2.2, OpenCSV 4.6, Commons FileUpload 1.5 and mixed Jackson versions support data exchange. The POM is authoritative.
- Review legacy dependencies including Log4j 1.2.17, disabled CSRF and container support before wider use. Security debug output was disabled and log levels reduced. Treat logs as sensitive. No framework upgrade or change to authentication policy is included.

## Build and test

Set JAVA_HOME to a full Java 8 JDK. Run from the repository root.

    mvn -v
    mvn -f Volytica/pom.xml test
    mvn -B -ntp -f Volytica/pom.xml clean verify

Maven 3.9.16 and Corretto 8u514 built this locally with a populated cache. On this Windows host Java rejected the Maven Central certificate. A process-only MAVEN_OPTS of `-Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.trustStore=NONE` allowed validation through Windows. Keep TLS verification enabled. A fresh cache needs Maven Central and the JasperSoft third-party repository for the patched iText dependency.

JUnit checks login error handling with a fake user service and resolves the actual XML data sources with synthetic properties, including missing password rejection. CI verifies the WAR on development pushes and PRs without runtime settings. Add controller and service tests per feature. Once fixtures exist, test DAO parameter and result contracts, station isolation, unauthorized requests, login/logout, imports and PDF output in a disposable environment. CI does not test JSP rendering or start Tomcat.

## Windows development login

Run **Start Local Login.cmd** from the repository root after the Java 8 build. Choose a fresh temporary password (12 or more characters, up to 72 UTF-8 bytes). Never use a work password. Leave the window open, wait for startup, then open [the local login page](http://127.0.0.1:18081/Volytica/UserLogin). Sign in as **developer** using the password you just chose. Stop with Ctrl+C in the launcher window before rebuilding. The password lasts only for this run.

The launcher expects a Windows development PC, sqlcmd, Windows SQL administration rights for creating and removing a temporary login, a default local SQL instance listening on port 1433 with mixed authentication, and the isolated FirehouseManager_Dev schema described in [database.md](database.md). It expects JDK 8 and Tomcat under ../tmp/jdk1.8.0_514 and ../tmp/apache-tomcat-8.5.100 relative to the checkout. For other paths use PowerShell with explicit parameters.

    powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File .\dev\local-login.ps1 -JavaHome C:\Tools\jdk8 -TomcatHome C:\Tools\tomcat8

Append -SmokeTest for a generated password, login JSP, rejected password, session, role and logout checks, followed by automatic shutdown. The wrapper uses RemoteSigned for that process only. The local server binds only 127.0.0.1 and has no manager or shutdown port. This mode is for local development only. Keep it off proxies and tunnels.

The launcher unpacks the normal WAR into a fresh ignored target directory, adds one provider from test classes and activates the local-login profile. This excludes the AD provider. A bcrypt hash goes to Tomcat. The regular WAR contains no local provider. Deploy only the regular WAR with the default AD configuration. The separate Compose environment still uses its directory placeholder.

The process creates a temporary SQL login with a random password and grants login, user synchronization and Get procedure execution only. Stop normally to remove it. Forced termination may leave an fhm_tmp_ login behind. Have the local DBA verify that no launch is active before removing an orphaned sandbox user and matching login. Maven clean clears staged Tomcat directories.

### Optional populated Windows copy

Use **Start Local Login - Real Data.cmd** only on the authorized local development PC. It passes -Populated to the same launcher. The normal launcher still uses synthetic data. Run one at a time. Both use the same loopback port. Stop with Ctrl+C before switching. The populated mode requires an existing isolated FirehouseManager_DevData database on the local default SQL instance. The launcher does not copy or refresh records. The application and reports must both target the same allowlisted database. The original FirehouseManager database is rejected.

The populated copy contains unmasked records. Keep the browser and SQL access private. Do not publish, tunnel, sync or commit the database or any exports. The legacy JSPs use external browser assets. Use synthetic mode for automated testing, screenshots, UI development and work that does not require real records. The local-only mode and its helper classes are excluded from the regular WAR.

## Compose sandbox

Requires Docker Desktop with a local Linux engine, Compose v2 with --wait, PowerShell and the built WAR. The legacy Tomcat 8.5 JDK 8 image targets the same minor line as Eclipse. Verify image availability and patch level before relying on it. SQL Server 2022 Developer is a local choice. Confirm database compatibility with the owner.

1. Review the SQL Server Developer license. If accepted, set `$env:FHM_LOCAL_ACCEPT_EULA='Y'` in PowerShell.
2. Run `./dev/start.ps1`. It generates separate random disposable passwords, creates FirehouseDev and grants a local app login schema SELECT and EXECUTE. SQL is unpublished. Tomcat binds to loopback on port 18080. Both services use an internal network. Local SQL trusts its self-signed certificate only in this sandbox. Docker administrators can inspect container environment values.
3. Supply approved, sanitized database scripts using the database container. For example, in PowerShell use the following with an ASCII script explicitly targeting FirehouseDev. Review scripts first and keep them outside the repository.

       Get-Content -Raw ./schema.sql | docker exec -i firehouse-dev-db-1 sh -c 'SQLCMDPASSWORD="$MSSQL_SA_PASSWORD" /opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -C -b -d FirehouseDev'

4. Check `docker logs firehouse-dev-web-1` locally and visit http://127.0.0.1:18080/Volytica/UserLogin with synthetic data only. An empty database cannot render login statistics. AD points to an unused container loopback address. Authenticated flows require a separately approved isolated test directory and matching synthetic accounts. Never enter real credentials. Browser asset requests can leave Docker.
5. Use `./dev/start.ps1 down` only when ready to discard all sandbox data. Rebuild and recreate after changes. No persistent database volume is configured.

## Manual WAR deployment to an authorized test environment

Configure these required process environment variables through the Tomcat service's secret manager before startup. Do not put secrets into the WAR, source, command line or JDBC URLs. Missing placeholders prevent initialization. Translate existing endpoint settings privately and use newly provisioned credentials.

| Variable | Meaning |
| --- | --- |
| FHM_DB_URL | SQL Server JDBC URL including application database |
| FHM_REPORT_DB_URL | Report JDBC URL, explicitly set even if identical |
| FHM_DB_USER | Dedicated least-privilege SQL login for both targets |
| FHM_DB_PASSWORD | Password delivered by the secret manager |
| FHM_AD_DOMAIN | Isolated AD domain |
| FHM_LDAP_URL | Isolated directory URL with trusted TLS |

Verify both databases grant only required reads and procedure execution. Stop the test instance, preserve its configuration and previous sanitized artifact, and move any stale exploded context outside webapps. Copy Volytica/target/Volytica-0.0.1.war to CATALINA_BASE/webapps/Volytica.war with unpackWARs enabled. Restart, check initialization logs and exercise the login page, role and station restrictions, one read-only list and a synthetic report. For rollback stop Tomcat, restore a known-safe WAR and matching external configuration and restart. Keep the instance stopped if only secret-bearing builds are available.

## Owner actions

Treat the SQL administrator credential and earlier report login as compromised. Review access logs, rotate affected and reused credentials, retire old access and restrict the replacement login. Remove old WARs and logs from distribution. After separate approval coordinate a history cleanup across branches, tags, clones, forks and cached reviews. A normal removal commit leaves deleted lines visible. No rotation or history rewrite is part of this change.
