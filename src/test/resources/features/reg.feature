Feature: Reg — Lo2ma Script Manual Test Cases

  @Lo2-REG-001 @FR-01
  Scenario: Register with valid required data
    Given open registration page
    When enter a valid name, unique email and phone number and password of at least 8 characters
    When submit the registration form
    Then registration form is displayed.
    Then the entered values are accepted by the form.
    Then the account is created and a success message or authenticated state is displayed.

  @LUQ-REG-002 @FR-01
  Scenario: Reject registration with an already registered email
    Given open registration page
    When enter valid name, existing email and valid password
    When submit the form
    Then registration form is displayed.
    Then the form accepts the field values for submission.
    Then registration is rejected and a clear duplicate-email message is displayed; no duplicate account is created.

  @LUQ-REG-003 @FR-01
  Scenario: Reject password shorter than 8 characters
    Given enter valid name, unique email and a 7-character password
    When submit the form
    Then the password value is entered.
    Then registration is blocked and a validation message explains the minimum 8-character rule.

  @LUQ-REG-004 @FR-01
  Scenario: Validate mandatory registration fields
    Given leave name, email and password empty
    When submit the form
    Then required fields remain empty.
    Then the form is not submitted and required-field validation is shown for missing mandatory fields.

  @LUQ-REG-005 @FR-01
  Scenario: Register with optional phone number omitted
    Given enter valid name, unique email and valid password; leave phone empty
    When submit the form
    Then required fields contain valid values; phone is blank.
    Then registration succeeds because phone number is optional.
