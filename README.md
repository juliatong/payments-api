# payments-api

Account lookup and transfer limits for the mobile and internet banking channels.

- `GET /accounts/lookup?accountId=…`: account holder and status, shown before a transfer is confirmed.
- `GET /accounts/{accountId}/limits`: daily transfer limits per channel.

Build and test: `mvn verify` (Java 21). Runs against PostgreSQL in every environment (`DB_URL`, `DB_USER`, `DB_PASSWORD`).

House rules: [docs/secure-coding-standard.md](docs/secure-coding-standard.md).
