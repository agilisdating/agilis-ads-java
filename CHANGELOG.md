# Changelog

All notable changes to this library are listed here. It follows [Semantic Versioning](https://semver.org).

## 0.3.0 (2 December 2026)

### Added

- Add test funds to your Test balance (`POST /balance/test-funds`): `client.balance().addTestFunds()`.

## 0.2.0 (29 November 2026)

### Added

- `client.offers().get(offerId)`: `GET /offers/{offer_id}` returns one of your Offers, with the same fields as an item of `offers().list()`. An Offer of another account or of the other mode, or a deleted one, raises `NotFoundException`.
- Offer analytics: `getTimeZone()`, `getByDay()` (views and clicks for each day, as `OfferAnalyticsDay`) and `getDemographics()` (views and clicks by age group and gender, as `OfferDemographics` and `AudienceSplit`). A hidden group's `AudienceGroup.getCount()` is `null`.

### Changed

- `Offer` now extends `ApiResponse`, so an Offer read with `get` carries `getLastResponse()`. Existing code is unaffected.
- The README follows the same layout as the other Agilis SDKs, with links to the developer hub, the SDKs and the MCP server.
- Clearer wording on who pays: a Live change is paid from the balance of the person who owns the API key; `organisation_balance` is the total of everyone's balances in the organisation.

## 0.1.0 (23 November 2026)

- First release: every operation of the Agilis Advertising REST API, typed parameters and responses, auto-paging, idempotency keys, retries, typed errors and webhook signature verification.
