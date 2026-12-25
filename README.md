# ShopCheckQA: E-Commerce Test Automation Framework

[![Tests](https://github.com/manojravi04/ShopCheck-QA-Framework/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/manojravi04/ShopCheck-QA-Framework/actions/workflows/tests.yml)

UI and API test automation for an online store, written in Java with Selenium, TestNG and REST Assured. Every push runs the full suite on Chrome and Firefox in GitHub Actions, and the latest results are published.

**[View the latest test report](https://manojravi04.github.io/ShopCheck-QA-Framework/)**

![Test report listing each UI and API test with its result and duration](docs/images/report.png)

## What is tested

The UI tests run against [SauceDemo](https://www.saucedemo.com/), a practice store. The API tests run against [DummyJSON](https://dummyjson.com/).

| Area | Scenarios |
|---|---|
| Login | Valid user, unknown user, wrong password, locked-out user, empty username, empty password |
| Products | Sort by name and price in both directions, open a product |
| Cart | Add several items, remove from the cart page, remove from the product list |
| Checkout | Complete an order, order total adds up, each required field is enforced |
| API | Product list, single product against a JSON schema, pagination, unknown products, rejected login |
| Known bugs | Eight documented defects, checked on every run |

## Bugs found

Testing turned up eight defects, written up with steps, expected and actual results in the **[bug reports](docs/bug-reports.md)**. Six come from an account SauceDemo breaks on purpose. Two affect normal users:

- **Unrounded total:** a $9.99 item plus a $49.99 item shows an item total of `$59.980000000000004`.
- **Empty orders:** checkout accepts an empty cart and confirms a $0 order.

## Technology

Java 17, Selenium WebDriver 4, TestNG, REST Assured, ExtentReports, Maven and GitHub Actions.

## Running the tests

You need JDK 17 or later, Maven and Google Chrome. Selenium downloads the matching driver itself.

```bash
git clone https://github.com/manojravi04/ShopCheck-QA-Framework.git
cd ShopCheck-QA-Framework
mvn test
```

| Command | What it does |
|---|---|
| `mvn test` | Runs everything in `testng.xml` |
| `mvn test -Dheadless=true` | Runs without opening a browser window |
| `mvn test -Dbrowser=firefox` | Runs on Firefox instead of Chrome |
| `mvn test -Dtest=LoginTest` | Runs one test class |

Any setting in `src/test/resources/config.properties` can be overridden with `-Dname=value`.

The report is written to `test-output/ExtentReport.html`, with a screenshot attached to each failed UI test.

## Project structure

```text
.github/workflows/tests.yml   CI: run tests, publish report
src/test/java/
├── api/      API tests
├── base/     Browser setup and teardown
├── pages/    Page objects: locators and page actions
├── tests/    UI tests: scenarios and assertions
└── utils/    Config, waits, screenshots and reporting
src/test/resources/config.properties
src/test/resources/schemas/  JSON schemas for API responses
docs/         Bug reports and images
testng.xml    Suite definition
```

## Design decisions

**Page Object Model.** Locators and clicks live in `pages/`, assertions live in `tests/`. When the site changes, only the page class needs updating.

**Explicit waits only.** The checkout test used to fail most of the time. Every SauceDemo page has an element with the class `title`, so after opening the cart the test could read the previous page's title. The cart and product pages now wait for an element unique to them, and the implicit wait was removed so the two kinds of wait don't mix.

**Parallel by class.** Four test classes run at once, which cut the suite from 63 to 32 seconds on my machine. Tests within a class run one after another, so each class can keep its browser in a simple field.

**Known bugs keep the build green.** Each known-bug test asserts the correct behaviour and expects that assertion to fail. The build stays useful while the bugs exist, and goes red when one is fixed so its report can be closed.

**Reporting in a TestNG listener.** Reporting started in the UI base class, which left API tests out of the report. A listener covers every test and keeps the base class to browser setup.

**An API that works from CI.** The API tests first used FakeStoreAPI, which returns 403 to GitHub's servers. DummyJSON accepts them, and returns a real 404 for a missing product.

## Author

**Manoj Ravichandran**

- [GitHub](https://github.com/manojravi04)
- [LinkedIn](https://www.linkedin.com/in/manoj-ravichandran-8b53b02b2/)
