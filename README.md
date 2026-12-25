# ShopCheckQA: E-Commerce Test Automation Framework

[![Tests](https://github.com/manojravi04/ShopCheck-QA-Framework/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/manojravi04/ShopCheck-QA-Framework/actions/workflows/tests.yml)

UI and API test automation for an online store, written in Java with Selenium, TestNG and REST Assured. Every push runs the full suite in GitHub Actions and publishes the results.

**[View the latest test report](https://manojravi04.github.io/ShopCheck-QA-Framework/)**

![Test report listing each UI and API test with its result and duration](docs/report.png)

## What is tested

The UI tests run against [SauceDemo](https://www.saucedemo.com/), a practice store. The API tests run against [DummyJSON](https://dummyjson.com/).

| Area | Scenario |
|---|---|
| Login | Valid user reaches the product page |
| Login | Wrong credentials show an error |
| Checkout | Add an item, check the cart, enter details and complete the order |
| Products API | Product list is returned |
| Products API | Single product has an ID, title and price |
| Products API | Unknown product returns 404 with a clear message |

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
testng.xml    Suite definition
```

## Design decisions

**Page Object Model.** Locators and clicks live in `pages/`, assertions live in `tests/`. When the site changes, only the page class needs updating.

**Explicit waits only.** The checkout test used to fail most of the time. Every SauceDemo page has an element with the class `title`, so after opening the cart the test could read the previous page's title. The cart and product pages now wait for an element unique to them, and the implicit wait was removed so the two kinds of wait don't mix.

**Reporting in a TestNG listener.** Reporting started in the UI base class, which left API tests out of the report. A listener covers every test and keeps the base class to browser setup.

**An API that works from CI.** The API tests first used FakeStoreAPI, which returns 403 to GitHub's servers. DummyJSON accepts them, and returns a real 404 for a missing product.

## Planned improvements

- Data-driven login tests, including locked-out and empty users
- Cart, sorting, required-field and order-total tests
- Bug reports for the defects in SauceDemo's `problem_user` account
- API schema validation
- Parallel and cross-browser runs

## Author

**Manoj Ravichandran**

- [GitHub](https://github.com/manojravi04)
- [LinkedIn](https://www.linkedin.com/in/manoj-ravichandran-8b53b02b2/)
