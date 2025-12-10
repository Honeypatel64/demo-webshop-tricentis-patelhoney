Feature: Login Feature
  In Order to perform successful login
  As a User
  I have to enter correct username and password

  @sanity
  Scenario: User should navigate to login page successfully
    Given I am on homepage
    When I click on login link
    Then I should see the message "Welcome, Please Sign In!"

  @smoke
  Scenario: Verify the error message with invalid credentials
    Given I am on homepage
    When I click on login link
    And I enter email "honey64@gmail.com"
    And I enter password "000000"
    And I click on login button
    Then I should see the login error message "Login was unsuccessful. Please correct the errors and try again. The credentials provided are incorrect"

  @regression
  Scenario: User should log in with valid credentials
    Given I am on homepage
    When I click on login link
    And I enter email "hp6401@gmail.com"
    And I enter password "000000"
    And I click on login button
    Then I should see the logout link displayed

  @regression
  Scenario: Verify that user should log out successfully
    Given I am on homepage
    When I click on login link
    And I enter email "hp6401@gmail.com"
    And I enter password "000000"
    And I click on login button
    And I click on logout link
    Then I should see the login link displayed

