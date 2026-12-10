# Proposal

## Why

This is the first feature of a new app.

- The user needs to record deposits (a fixed-term deposit or a deposit to an account).
- The user needs to see how much money they have, per place and currency.

This change sets up the ledger that later operations will build on.

Refer to [`doc/glossary.md`](/doc/glossary.md) for the meaning of the terms used here.

Examples:

- Ledger
- Ledger entry
- Operation
- Deposit

## What Changes

- Add a ledger: an append-only record of everything that happened to the money.
  - Entries are never edited or deleted.
- Add places: containers such as a bank, exchange or wallet.
  - A place can hold several accounts or fixed-term deposits.
- Add currencies: the currencies that can be used in a deposit.
  - Only `UYU` and `USD` for now.
  - Stored in the database after its creation.
- Add operations: one user action that writes one or more entries to the ledger.
  - Every operation has a date.
  - Operations are never edited or deleted.
  - Every ledger entry belongs to an operation.
  - Add two kinds of operation.
    - They are different operations, even though both put money in a place.
      - Add deposits: an operation with a single entry that adds money to a place.
        - A deposit can open a new account in that place.
        - Or it can add money to an existing account.
      - Add fixed-term deposit creation: an operation that creates a fixed-term deposit.
        - It is not a deposit.
        - The user records:
          - When it started.
          - When it finishes.
          - The account.
          - The currency.
- Add balances: derived by summing entry amounts per place and currency.
  - Balances are never stored.
  - No separate balance or "investment" table.
- Expose REST endpoints to record a deposit and to see the balance.

## Capabilities

### New Capabilities

- `ledger`: append-only entries.
- `balances`: balances derived from the ledger entries, per place and currency, never stored.
- `places`: containers (bank, exchange, wallet) that can hold several accounts or fixed-term deposits.
- `currencies`: the supported currencies (`UYU`, `USD`), seeded in the database.
- `operations`: a user action that writes one or more ledger entries, with a date.
- `deposits`: an operation that adds money to a place with a single ledger entry.
- `fixed-term-deposits`: an operation that creates a fixed-term deposit, with its start date and end date.

### Modified Capabilities

None. There are no existing specs.

## Impact

- Database:
  - New tables for places, currencies, operations and ledger entries.
  - Seed data for `UYU` and `USD`.
- API: new endpoints to record a deposit and to see the balance.
- Documentation: `doc/db.md` may need the schema and seed notes.
- Dependencies: none expected.
