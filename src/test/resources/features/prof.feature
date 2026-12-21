Feature: Prof — Lo2ma Script Manual Test Cases

  @LUQ-PROF-001 @FR-04
  Scenario: Edit profile name
    Given open profile page
    When change profile name and save
    When reload profile page
    Then current profile information is displayed.
    Then new name is submitted.
    Then updated name remains saved.

  @LUQ-PROF-002 @FR-04
  Scenario: Add saved phone number
    Given open phone management section
    When add a valid phone number
    Then saved phone list and add action are displayed.
    Then phone number is saved and appears in the list.

  @LUQ-PROF-003 @FR-04
  Scenario: Edit saved phone number
    Given choose an existing saved phone and edit it
    When enter a new valid phone and save
    When reload profile
    Then phone edit control is displayed.
    Then phone is updated.
    Then updated phone remains saved.

  @LUQ-PROF-005 @FR-04
  Scenario: Manage saved addresses and default address
    Given add two valid delivery addresses
    When set one address as default
    When reload profile
    Then both addresses are saved.
    Then selected address becomes the only default address.
    Then the selected default address remains marked as default.

  @LUQ-PROF-006 @FR-04
  Scenario: Pre-fill default address and phone in later order
    Given start a new order and open checkout
    When inspect delivery fields
    Then checkout form is displayed.
    Then default address and phone are pre-filled.
