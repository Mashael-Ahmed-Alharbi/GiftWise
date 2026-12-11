# Revised preparation verification

The database schema is unchanged from the preceding version. JSP pages and static fragments were formatted; the UI was simplified. JSP API 2.3.3 and EL API 3.0.0 are now declared in pom.xml with provided scope. The two local account hashes were regenerated for the requested password.

## Checks executed for this revision

- Stage 1: 6 production Java files compiled with javac --release 17 against locally installed Servlet/JSP/EL APIs.
- Stage 2: 13 production Java files compiled with javac --release 17 against locally installed Servlet/JSP/EL APIs.
- Stage 3: 22 production Java files compiled with javac --release 17 against locally installed Servlet/JSP/EL APIs.
- Stage 4: 26 production Java files compiled with javac --release 17 against locally installed Servlet/JSP/EL APIs.
- Stage 5: 29 production Java files compiled with javac --release 17 against locally installed Servlet/JSP/EL APIs.
- 11 JSP files checked for balanced tags with static includes expanded and dynamic include paths verified. This is not a JSP compiler run.
- POM and web.xml parsed as XML.
- Schema SQL is byte-identical to the previous archive.

## Standalone Java checks

```text
PASS | Password hash verifies
PASS | Incorrect password rejected
PASS | Random salt
PASS | Admin seed hash present
PASS | Admin seed password matches
PASS | User seed hash present
PASS | User seed password matches
PASS | Valid registration
PASS | Invalid email rejected
PASS | Admin route denied to USER
PASS | Saved list requires USER
PASS | Valid recommendation input
PASS | Negative age rejected
PASS | Unknown interest rejected
PASS | Matching and budget combined
PASS | General fallback
PASS | No results under small budget
PASS | Age boundary
PASS | Budget boundary
PASS | Negative budget rejected
PASS | Invalid decimal rejected
PASS | Valid admin gift
PASS | Reversed age range rejected
PASS | JSON escapes quotes and newlines
Offline checks passed: 24
```

## Not executed here

Maven, MySQL, Tomcat/Jasper and JUnit/Selenium dependencies are unavailable in this environment, and Maven Central DNS resolution fails. Eclipse/WTP validation, Maven dependency resolution, actual JSP compilation and rendering, MySQL script execution, JUnit/Surefire, HTTP integration and Selenium tests must be verified on the user's machine. No Git history or code-review evidence has been fabricated.
