# Database design

The accepted Chen conceptual diagram contains four entities (USERS, GIFTS, INTERESTS, OCCASIONS) and three binary many-to-many relationships: SAVES, MATCHES and SUITABLE_FOR. SAVES has the attribute saved_date. The three relationships map to three junction tables, resulting in seven tables. The composite primary keys prevent duplicate links.

| Table | Primary key | Foreign keys |
|---|---|---|
| users | user_id | — |
| gifts | gift_id | — |
| interests | interest_id | — |
| occasions | occasion_id | — |
| gift_interests | gift_id, interest_id | gifts, interests |
| gift_occasions | gift_id, occasion_id | gifts, occasions |
| saved_gifts | user_id, gift_id | users, gifts |

The `database/01_schema.sql` file is the physical schema. `02_seed.sql` initializes 84 example gifts, 12 interests, 8 occasions, and two local accounts. Prices are illustrative catalogue data in SAR, not live store prices. The proposal's device-local saved list is now stored per user in MySQL. Authentication and the admin role are additions needed for Phase 2.

The gift age range is inclusive (0–120), price is a DECIMAL(10,2), and links use InnoDB foreign keys. Deleting a gift removes related interest, occasion and saved-gift links; deleting a user removes their saved list. Recipient details are not persisted in the database. The last successful search query is held temporarily in the session for returning to results.

In MySQL Workbench, use Database > Reverse Engineer, select giftwise_db, and generate the EER diagram from the actual schema after importing both scripts. Use the Chen diagram separately from the Workbench physical schema.
