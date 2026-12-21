Feature: Staff — Lo2ma Script Manual Test Cases

  @LUQ-STAFF-001 @FR-19
  Scenario: Display new orders sorted most recent first
    Given open staff order management
    When compare order creation times
    Then orders list is displayed.
    Then the newest order appears before older orders.

  @LUQ-STAFF-002 @FR-19, FR-10
  Scenario: View order details and customer note
    Given open the order in staff dashboard
    When inspect items, delivery details and note
    Then order details are displayed.
    Then staff can view the order contents and the general order note.

  @LUQ-STAFF-003 @FR-15, FR-19
  Scenario: Move order through valid status sequence
    Given change Pending to Preparing
    When change Preparing to Ready
    When change Ready to Out for Delivery
    When change Out for Delivery to Delivered
    Then order status becomes Preparing.
    Then order status becomes Ready.
    Then order status becomes Out for Delivery.
    Then order status becomes Delivered.

  @LUQ-STAFF-004 @FR-15
  Scenario: Reject invalid order status transition
    Given attempt to change Pending directly to Ready or Delivered
    When submit or apply the status change
    Then invalid transition is attempted.
    Then system rejects the invalid transition and order status remains unchanged.
