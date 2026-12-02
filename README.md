# Toolshop Playwright Framework

UI test automation framework for https://practicesoftwaretesting.com
built with **Playwright (Java)**, **TestNG** and **Maven**.

## Features
- Page Object Model
- Config file with command-line overrides (`-Dbrowser`, `-Dheadless`)
- Chromium, Firefox and WebKit support
- Parallel execution (TestNG, by class)
- Data-driven tests with `@DataProvider`
- Screenshots on failure + ExtentReports HTML report
- Retry analyzer (one retry, logged)

## Run
    mvn clean test
    mvn clean test -Dbrowser=firefox -Dheadless=true

## Reports
- HTML report: `reports/ExtentReport.html`
- Failure screenshots: `screenshots/`