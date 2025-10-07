Feature: Login Page

Scenario: Successful Login
    Given user is on login page
    Then the title of page should be "nopCommerce demo store. Login"
    And I enter UserID "admin@yourstore.com"
    And I enter Password "admin"
    And I click on Login Button
    Then the title of page should be "Dashboard / nopCommerce administration"

