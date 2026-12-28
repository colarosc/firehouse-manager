# Firehouse Manager

Volytica is a Java 8 Spring MVC application deployed as a WAR on Tomcat. Start with the [development and deployment guide](docs/development.md), [SQL Server inventory](docs/database.md) and [agent instructions](AGENTS.md).

From the repository root with a Java 8 JDK and Maven 3.9, run `mvn -B -ntp -f Volytica/pom.xml clean verify`. This does not require a live database or directory. Running the application requires six external settings and a provisioned database. Historical builds contain exposed credentials and must not be redistributed.

For the Windows sandbox, see [local developer login](docs/development.md#windows-development-login). The launcher provides its own settings and does not require AD.
