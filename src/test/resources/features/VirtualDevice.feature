Feature: Android test Settings
  @VirtualDevice
  Scenario: Search for a setting option in Android Settings app
    Given I have opened the Android Settings app
    And I swipe to up at Setting Home Page
    And I swipe to down at Setting Home Page
    And I click on the search bar in the Settings app

