Feature: login
Background:
 Given I launch the browser
   When I navigate to url
   And I enter username as "admin@yourstore.com" and password as "admin"
   And  I click on login button 
   Then page title should be "Dashboard / nopCommerce administration"
Scenario: Valid login
   When I click on logout button
   Then page title should be "nopCommerce demo store. Login"
   And I close browser




    