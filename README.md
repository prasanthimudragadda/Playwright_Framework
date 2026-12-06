# Toolshop Playwright Framework

UI and API test automation framework for https://practicesoftwaretesting.com
built with **Playwright (Java)**, **TestNG** and **Maven**.

## Features
- Page Object Model
- Config file with command-line overrides (`-Dbrowser`, `-Dheadless`)
- Chromium, Firefox and WebKit support
- Parallel execution (TestNG, by class)
- Data-driven tests with `@DataProvider`
- Screenshots on failure + ExtentReports HTML report
- Retry analyzer (one retry, logged)
- Playwright tracing on failure (open zip at https://trace.playwright.dev)
- Jenkins CI: Declarative Jenkinsfile, browser parameter, Git polling, nightly run
- API tests with Playwright APIRequestContext (search, login with token, invalid login)
- Login reuse with storageState (log in once in @BeforeSuite, opt in per test class)

## Run
    mvn clean test
    mvn clean test -Dbrowser=firefox -Dheadless=true

## Reports
- HTML report: `reports/ExtentReport.html`
- Failure screenshots: `screenshots/`
- Failure traces: `traces/`