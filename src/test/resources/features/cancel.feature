Feature: Cancel — Lo2ma Script Manual Test Cases

  @LUQ-CANCEL-001 @FR-17
  Scenario: Allow customer to cancel Pending order
    Given open the Pending order
    When select Cancel Order and confirm if prompted
    When inspect order status
    Then order details are displayed.
    Then cancellation is accepted.
    Then order status changes to Cancelled.

  @LUQ-CANCEL-002 @FR-17
  Scenario: Prevent customer from cancelling non-Pending order
    Given open the non-Pending order
    When check cancellation controls or attempt cancellation
    Then order details are displayed.
    Then customer cancellation is unavailable or rejected; order status remains unchanged.

  @LUQ-CANCEL-003 @FR-17
  Scenario: Allow staff/admin to cancel before Delivered
    Given open the target order in staff/admin order management
    When select cancel action
    When inspect order status
    Then order details are displayed.
    Then cancellation is accepted.
    Then order status changes to Cancelled.

  @LUQ-CANCEL-004 @FR-17
  Scenario: Prevent staff/admin cancellation after Delivered
    Given open Delivered order
    When attempt cancellation if an action is exposed
    Then order details are displayed.
    Then cancellation is blocked or unavailable and status remains Delivered.
