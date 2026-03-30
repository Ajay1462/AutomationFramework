Feature: Browser Feature
  @Browser
  Scenario:Verify Browser Tab functionality
    Given User is on the Dashboard page
    When I click on the Browser Tab
    Then Browser Tab text should be displayed
    When I click on the Browser Tab button
    Then a new browser tab should open
    When I close the new tab
    Then the Browser page should be displayed again
