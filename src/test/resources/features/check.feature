Feature: Check — Lo2ma Script Manual Test Cases

  @LUQ-CHECK-001 @FR-10
  Scenario: Prevent checkout with empty cart
    Given open checkout
    When attempt to place the order
    Then checkout page is displayed or user is redirected to cart.
    Then order submission is blocked and the user is informed that the cart is empty.

  @LUQ-CHECK-002 @FR-10, FR-11, FR-12
  Scenario: Place delivery order with valid data
    Given open checkout from the cart
    When enter a valid delivery address and phone number
    When enter an optional general order note
    When select Cash on Receipt
    When confirm the order
    Then checkout form is displayed.
    Then delivery details are accepted.
    Then the note is accepted and associated with the whole order.
    Then cash payment method is selected.
    Then the order is successfully submitted and receives Pending status.

  @LUQ-CHECK-003 @FR-11
  Scenario: Block order when delivery address is missing
    Given open checkout and leave delivery address empty
    When complete other required fields and submit order
    Then address is blank.
    Then order submission is blocked and address validation is displayed.

  @LUQ-CHECK-004 @FR-11
  Scenario: Block order when phone number is missing
    Given open checkout and leave phone number empty
    When complete other required fields and submit order
    Then phone is blank.
    Then order submission is blocked and phone validation is displayed.

  @LUQ-CHECK-006 @FR-10
  Scenario: Submit order with optional note omitted
    Given leave general order note empty
    When complete required delivery and payment data
    When confirm order
    Then note remains blank.
    Then required fields are valid.
    Then order is accepted because the general note is optional.

  @LUQ-CHECK-008 @NFR-04
  Scenario: Verify server-calculated order total
    Given record displayed item prices and cart total
    When submit a valid order
    When compare persisted order total with server-side calculation
    Then expected total is calculated from current menu prices.
    Then order is created.
    Then stored order total is calculated by the server and matches the valid item quantities and prices; client-side manipulation does not change it.
