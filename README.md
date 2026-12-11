# Web Automation – SauceDemo (Katalon Studio)

Automated UI tests for [SauceDemo](https://www.saucedemo.com/) covering login, cart, checkout and a full purchase flow.

## Features
- Smoke and regression test suites.
- Data files for login and checkout test data.
- Reusable objects in `Object Repository/`.
- Custom keyword `verifyTotals` (`Keywords/saucedemo/CheckoutKeywords.groovy`) to check checkout totals.

## Test suites

| Suite | Test cases | Latest recorded result |
|---|---|---|
| `TS-SMOKE` | 4 | 4 passed (1 Dec 2026) |
| `TS-REGRESSION` | 18 | 18 passed (1 Dec 2026) |

## Requirements
- Katalon Studio 11.5.0 (the version used to build this project)
- Microsoft Edge (Chromium)

## How to run
1. Clone the repository.
2. In Katalon Studio, choose **File > Open Project** and select the `SaucedemoKatalon` folder.
3. Open `Test Suites/TS-SMOKE` or `Test Suites/TS-REGRESSION`.
4. Select **Edge Chromium** and click **Run**.

## Author
Salma Pratiwi
