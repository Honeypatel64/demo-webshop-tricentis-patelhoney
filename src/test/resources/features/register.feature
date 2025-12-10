@Register
Feature: Register

  @sanity
  Scenario: Verify user should navigate to register page successfully
    Given I am on homepage
    When I click on register link
    Then I should see "Register" text on register page

  @smoke
  Scenario: Verify that First Name, Last Name, Email, Password, and Confirm Password fields are mandatory
    Given I am on homepage
    When I click on register link
    And I click on the Register button
    Then I should see error message "First name is required."
    And I should see error message "Last name is required."
    And I should see error message "Email is required."
    And I should see error message "Password is required."
    And I should see error message "Confirm Password is required."

  @regression
  Scenario: verify that user should create account successfully
    Given I am on homepage
    When I click on register link
    And I select gender "Female"
    And I enter first name "Honey"
    And I enter last name "Patel"
    And I enter email "honeypatel12@gmail.com"
    And I enter password "hp1234"
    And I enter confirm password "hp1234"
    And I click on the Register button
    Then I should see the registration success message "Your registration completed"

