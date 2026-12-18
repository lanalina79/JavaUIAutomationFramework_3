Feature: Registration Flow

  Background:
    Given the HomePage is accessed
    And user navigates to Signup popup

  Scenario: Perform successful signup


    And Signup form populated with valid data
    When "Sign Up" button is clicked
    Then "successful" keyword is visible to user

  @duplicateUser
  Scenario: User already exists validation

    And user has already registration
    When user enters same credentials
    And "Sign Up" button is clicked
    Then "This user already exist." is visible to user


  Scenario: User is not registered without mandatory field values populated

    When "Sign Up" button is clicked
    Then "Please fill out Username and Password." is visible to user

  @SuccessfulRegisterMap
  Scenario: User is registered with mandatory field values populated

    And Signup form populated with valid data:
      | username | RANDOM |
      | password | RANDOM |

    When "Sign Up" button is clicked
    Then "successful" keyword is visible to user
