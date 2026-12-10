Feature: Registration Flow

  Scenario: Perform successful signup
    Given the HomePage is accessed
    And user navigates to Signup popup
    And Signup form populated with valid data
    When "Sign Up" button is clicked
    Then "successful" keyword is visible to user

  @duplicateUser
  Scenario: User already exists validation
    Given the HomePage is accessed
    And user has already registration
    And user navigates to Signup popup
    When user enters same credentials
    And "Sign Up" button is clicked
    Then "This user already exist." is visible to user


  Scenario: User is not registered without mandatory field values populated
    Given the HomePage is accessed
    And user navigates to Signup popup
    When "Sign Up" button is clicked
    Then "Please fill out Username and Password." is visible to user