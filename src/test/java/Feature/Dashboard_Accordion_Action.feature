Feature: Dashboard Verification
  Scenario: Dashboard Verification Scenario
    Given User is on the Dashboard page
    When I click on Collapsed Icon
    Then Left side menu should not be visible
    Then Testing Arena main heading should be visible
    When User scrolls to the bottom of the page
    Then Bottom of the page should be reached


  @Accordion
  Scenario: Accordion Test
    Given User is on the Dashboard page
    When I click on Accordion Menu
    Then Verify Accordion Page Name is displayed
    When I click on platform portability
    Then platform portability Description is displayed
    When I click on Language support
    Then Language support Description is displayed
    When I click on Selenium grid
    Then Selenium grid Description is displayed

  @Action
  Scenario: Action Test
    Given User is on the Dashboard page
    When I click on Action Menu
    Then Verify Action Page Name is displayed
    When I drag element Left to right
    Then Verify element is in right space
    When I drag element Right to left
    Then Verify element is in left space

  @ClickHold
  Scenario: Action Click and hold Test
    Given User is on the Dashboard page
    When I click on Action Menu
    Then Verify Action Page Name is displayed
    When Click and Hold Button
    Then I verify the Click and hold Text
    When I Released button
    Then I Verify the Released Text

  @DoubleClick
  Scenario: Action Double click Test
    Given User is on the Dashboard page
    When I click on Action Menu
    Then Verify Action Page Name is displayed
    When I double click element
    Then Verify Double click message


  @HoldShift
  Scenario: Action HoldShift Test
    Given User is on the Dashboard page
    When I click on Action Menu
    Then Verify Action Page Name is displayed
    When I Hold Shift and Click element
    Then Verify HoldShift Click Message



