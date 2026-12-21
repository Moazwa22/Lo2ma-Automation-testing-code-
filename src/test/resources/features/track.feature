Feature: Track — Lo2ma Script Manual Test Cases

  @LUQ-TRACK-001 @FR-16
  Scenario: View current order status and progress bar
    Given open customer orders page
    When select a confirmed order
    When inspect status and visual progress bar
    Then customer's orders are displayed.
    Then order details open.
    Then current status and corresponding progress are displayed.

  @LUQ-TRACK-002 @FR-16
  Scenario: Update tracking bar after status change
    Given record the current order status
    When change status using staff account
    When observe customer tracking view
    Then current status is visible.
    Then status is advanced to the next permitted state.
    Then progress bar reflects the new status within 10 seconds.
