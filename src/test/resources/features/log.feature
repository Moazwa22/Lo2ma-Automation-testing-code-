Feature: Log — Lo2ma Script Manual Test Cases

  @LUQ-LOG-001 @FR-02
  Scenario: Log in with valid credentials
    Given open login page
    When enter the registered email and correct password
    When submit login form
    Then login form is displayed.
    Then credentials are entered.
    Then user is authenticated and redirected to the appropriate customer page.

  @LUQ-LOG-002 @FR-02
  Scenario: Reject login with incorrect password
    Given open login page
    When enter registered email and incorrect password
    When submit login form
    Then login form is displayed.
    Then credentials are entered.
    Then login is rejected and an error message is displayed; protected customer data is not shown.

  @LUQ-LOG-003 @FR-02
  Scenario: Reject login with unregistered email
    Given enter an unregistered email and any password
    When submit login form
    Then credentials are entered.
    Then login is rejected and a clear error message is displayed.
