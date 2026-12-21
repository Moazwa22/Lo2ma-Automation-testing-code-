# Lo2ma Script — Automation Testing (Selenium + Cucumber)

Generated from the manual test cases file `Luqma_Software_Test_Cases_and_RTM.xlsx`
(52 manual test cases: 51 Pass, 1 Fail).

Target site: https://lo2ma-script.ahmedmagdy.tech

## Structure
- `src/test/resources/features/*.feature` — one feature file per module
  (registration, login, menu, cart, checkout, orders, tracking, cancel,
  history, profile, staff, admin), each scenario tagged with its manual
  test case ID and requirement ID.
- `src/test/java/com/lo2ma/pages/` — DriverFactory + page object with
  text-based locators (no brittle CSS selectors).
- `src/test/java/com/lo2ma/steps/` — step definitions.
- `src/test/java/com/lo2ma/runners/` — Cucumber JUnit runner.

## Run
Requirements: Java 17+, Maven, Chrome.

    mvn test
    mvn test -Dcucumber.filter.tags="@LUQ-MENU-003"

Report: `target/cucumber-report.html`

## Note
The feature files carry the exact manual steps and expected results.
Generic step definitions open the site and assert the page renders;
tighten each scenario's actions/assertions in `Lo2maSteps.java`
as you execute them against the live UI.

## Page Object Model
- pages/: BasePage + HomePage, MenuPage, ProductPage, LoginPage,
  RegisterPage, CartPage, CheckoutPage, AccountPage, OrdersPage,
  StaffPage, AdminPage — locators verified against the live site
  (routes /menu /login /signup /cart /checkout /account /product/{id}).
- steps/: one step-definition class per page + CommonSteps.
- hooks/: Hooks.java — browser setup, failure screenshot, teardown.
- runners/: RunCucumberTest.
