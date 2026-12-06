# Toolshop Playwright Framework

UI and API test automation framework for https://practicesoftwaretesting.com
built with **Playwright (Java)**, **TestNG** and **Maven**.

## Tech stack
Java 21 · Playwright 1.65 · TestNG 7 · Maven · ExtentReports 5 · Jenkins

## Features
- Page Object Model
- Config file with command-line overrides (`-Dbrowser`, `-Dheadless`)
- Chromium, Firefox and WebKit support
- Parallel execution (TestNG, by class)
- Data-driven tests with `@DataProvider`
- Smoke and full regression suites using TestNG groups
- Screenshots on failure + ExtentReports HTML report
- Retry analyzer (one retry, logged)
- Playwright tracing on failure (open zip at https://trace.playwright.dev)
- Jenkins CI: Declarative Jenkinsfile, browser parameter, Git polling, nightly run
- API tests with Playwright APIRequestContext (search, login with token, invalid login)
- Login reuse with storageState (log in once in @BeforeSuite, opt in per test class)

## Prerequisites
- Java 21
- Maven 3.9+
- Browsers are downloaded automatically by Playwright on the first run

## Project structure
    src/main/java
      config/      ConfigReader – reads config.properties, -D overrides
      factory/     PlaywrightFactory – browser, context, tracing, storageState
      pages/       Page objects (Home, Login, Account, Product, Register)
    src/test/java
      base/        BaseTest – setup/teardown, login state, trace on failure
      tests/       UI and API test classes
      listeners/   TestListener – Extent report + screenshots
      retry/       RetryAnalyzer + RetryTransformer
    src/test/resources/config.properties
    testng.xml     Full regression suite
    smoke.xml      Smoke suite (tests in the "smoke" group)
    Jenkinsfile    CI pipeline

## Test coverage
| Area     | UI tests                                   | API tests                    |
|----------|--------------------------------------------|------------------------------|
| Login    | Valid login, invalid login (3 data sets)   | Login + token, invalid login |
| Search   | Search products                            | Search products              |
| Cart     | Add product to cart                        |                              |
| Register | Register new user and log in               |                              |
| Account  | Open account page with saved login state   |                              |

## Run
    mvn clean test                                   # full regression (testng.xml)
    mvn clean test -DsuiteXmlFile=smoke.xml          # smoke tests only
    mvn clean test -Dbrowser=firefox -Dheadless=true # other browser, headless

## Reports
- HTML report: `reports/ExtentReport.html`
- Failure screenshots: `screenshots/`
- Failure traces: `traces/`