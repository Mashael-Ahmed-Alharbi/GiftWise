# Testing plan

Run the unit tests first, then database integration tests against a local test database initialized by the seed, and finally automated tests with Tomcat running. Record actual pass/fail/skip results, environment and date. Do not report planned tests as executed.

| Module | Test class | Type / focus |
|---|---|---|
| Foundation | DatabaseTest | DB connection, seven tables, invalid FK |
| Accounts | AuthTest | Password hashing, validation, permissions |
| Accounts | UserDaoTest | Register, duplicate email, authenticate |
| Recommendation | RecommendationTest | Matching, fallback, ranking, limit |
| Recommendation | FindInputTest | Input validation, JSON escaping |
| Recommendation | CatalogueTest | Proposal scenario with actual catalogue |
| Recommendation | RecommendationApiTest | HTTP API, invalid age, access denial |
| Budget & saved | BudgetTest | Budget boundary, invalid values |
| Budget & saved | SavedGiftDaoTest | Save/remove, duplicate prevention, user isolation |
| Administration | GiftInputTest | Gift form validation |
| Administration | AdminGiftDaoTest | Add/update/delete and relationship persistence |
| Administration | GiftWiseBrowserTest | Automated browser registration, sign-in, recommendation, saving, error and access denial |

Additional manual checks: correct login, failed login, password confirmation mismatch, empty results at budget 1 SAR, fallback with age 4 / Graduation / Gaming (if no general ideas remain, choose a matching age and a rare combination), two saved ideas, remove a saved gift, admin create/update/delete, direct URL access as a USER, and logout. Try a temporarily unavailable database and confirm a generic error instead of a stack trace. For a deterministic fallback using seed data choose age 4, Birthday, Photography: the catalogue has age-appropriate gifts for the occasion but no Photography matches.

Capture evidence after running: successful health URL, MySQL tables/EER, valid scenario results, saved list, validation error, admin CRUD, API JSON/400, JUnit reports, Selenium result and genuine Git review/PR. Avoid exposing passwords, hashes, or session cookies.
