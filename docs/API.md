# Recommendation REST API

GET `/api/recommendations?age=23&occasion=2&interest=1&interest=2&budget=150`

The endpoint reads catalogue data and returns at most five gift ideas as JSON. Sign in as a USER first; authentication uses the same session cookie as the website. Age is a whole number from 0 to 120. Occasion and interests are database IDs; repeat the `interest` parameter for multiple interests. Budget is optional after the budget module is integrated.

Example response shape (illustrative, not a captured result):

```json
{"general":false,"recommendations":[{"gift_id":1,"gift_name":"Instant Film Pack","description":"A pack of instant photo film for compatible cameras.","price":65.00,"reason":"Matches Photography, Travelling and suits Graduation for this age."}]}
```

| HTTP status | Meaning |
|---|---|
| 200 | Successful query, including an empty shortlist |
| 400 | Invalid input |
| 401 | No signed-in user |
| 403 | Not a USER |
| 503 | Catalogue database unavailable |

For the example, sign in as Noura and open the API URL in the same browser tab/session. Use the invalid age `-1` for the error response. Do not publish session cookies or real account data.
