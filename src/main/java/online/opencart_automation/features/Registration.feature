Feature: Registration Flow

  Background:
    Given the HomePage is accessed
    And the "signUpButton1" button from "HomePage" is clicked

  Scenario: Perform successful signup

    And Signup form populated with valid data
    When the "signupButton" button from "SignUpPopUp" is clicked
    Then "successful" keyword is visible to user

  @duplicateUser
  Scenario: User already exists validation

    And user has already registration
    And the "signUpButton1" button from "HomePage" is clicked
    When user enters same credentials
    And the "signupButton" button from "SignUpPopUp" is clicked
    Then "This user already exist." is visible to user


  Scenario: User is not registered without mandatory field values populated

    When the "signupButton" button from "SignUpPopUp" is clicked
    Then "Please fill out Username and Password." is visible to user

  @SuccessfulRegisterMap
  Scenario: User is registered with mandatory field values populated

    And Signup form populated with valid data:
      | username | RANDOM |
      | password | RANDOM |

    When the "signupButton" button from "SignUpPopUp" is clicked
    Then "successful" keyword is visible to user
