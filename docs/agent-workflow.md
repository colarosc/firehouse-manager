# Working with Codex

Start in the repository folder containing AGENTS.md and Volytica. Use a new thread for a new feature. Include the module, current behavior, desired behavior and one example that can be checked with fictional data. Mention whether you want investigation only or implementation.

## First exercise

> Use fhm_architect and fhm_qa to trace the Activity list from the JSP to the stored procedure. Identify where station access is enforced and propose one synthetic regression test for a different station. Report file paths and open questions. Do not edit files, run the application or connect to SQL Server.

## Implementation example

> Improve the Activity list empty state. Keep the existing filters and permissions. Use fhm_ui for the view and fhm_qa for verification. Have fhm_reviewer check the diff. Show which scenarios passed and prepare a draft PR.

## Roles

| Agent | Assignment |
| --- | --- |
| fhm_architect | Trace behavior and identify affected contracts |
| fhm_java | Implement MVC, service and Hibernate changes |
| fhm_sql | Review procedure contracts and draft reversible SQL |
| fhm_ui | Update JSPs, tags and browser behavior |
| fhm_qa | Design and run tests with synthetic inputs |
| fhm_security | Review roles, station boundaries and information exposure |
| fhm_reviewer | Independently review correctness and regression risk |

These are project instructions. All roles inherit the parent session’s access. Read-only review is a working convention. Never assume a role name enforces access control.

## Verification

1. Confirm the intended base branch and inspect the working tree. If the base predates the Java 8 baseline, avoid rebuilding a historical WAR containing credentials.
2. Check that the local Tomcat launcher is stopped before Maven clean. Its live files are under Volytica/target. For agent-only changes validate the TOML and instruction files without rebuilding the application.
3. For application changes run the Java 8 tests and WAR verification described in [development.md](development.md). Run targeted checks on the synthetic sandbox only. The HTTP smoke test does not run JavaScript.
4. Report the tested revision, results, skipped checks and rollback. Keep private records, connection credentials and historical secret-bearing diffs out of reports. If GitHub blocks PR creation, provide a branch comparison link and draft summary.
