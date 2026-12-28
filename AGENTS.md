# Firehouse Manager

- Branch from current development. Check status and existing changes before editing. Keep commits scoped and open a draft PR targeting development with checks, gaps, rollout and rollback. Never merge or deploy automatically.
- Preserve Java 8, javax.servlet, JSP/JSTL, Spring 5.2.1, Hibernate and the WAR. Discuss framework upgrades first. Build from the root with a Java 8 JDK using `mvn -B -ntp -f Volytica/pom.xml clean verify`. Confirm Maven's JDK with `mvn -v`.
- Under Volytica/src/main trace each feature through webapp/WEB-INF/views, tags and resources/js, com.volytica.controller, services, DAOs and mapped results. Check com.fhm as well. Review spring-config.xml and security rules. Preserve request names, session station scope, permissions and stored procedure parameter order.
- Add a focused regression test under Volytica/src/test/java. Use synthetic data and fakes. Never point tools or tests at production, real AD, shared databases or local backups. No auth bypass. Document untested integration paths.
- For SQL changes obtain approved definitions first. Include forward and rollback scripts, permissions and test cases. Update docs/database.md. For reports review JRXML, parameters, subreports and output with synthetic fixtures.
- No secrets, personal records, dumps, WARs or debug logs in Git, PR text or chat. Avoid printing old config and diffs that include deleted secrets. Do not rotate credentials or rewrite history without owner authorization. See docs/development.md.
