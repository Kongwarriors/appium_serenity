Feature: Android test Android Source Code Examples App

  Background:
    Given I have opened the Android Source Code Examples App
    And I click button OK in warning pop up
    And I click button only use app
    Then I verify System popup is invisible

  @TestSearchInApp @PhysicalDevice
  Scenario: Search something in Android Source Code Examples App
    When I click link label "Search in app"
    And I enter "Call a number" to search text box
    Then I verify block "Call a number" is displayed

  @TestCodeExamples @PhysicalDevice
  Scenario: Open Code Examples in Android Source Code Examples App
    When I click link label "Code Examples"
    And I swipe up at Code Examples Page
    And I swipe down at Code Examples Page