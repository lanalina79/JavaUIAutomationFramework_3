Feature: Login Flow Tests


  @ErrorLogin
  Scenario Outline: Error message is displayed when login with invalid <attribute>
    Given the "https://www.demoblaze.com/" link is accessed
    And the "logInButton1" button from "HomePage" is clicked
    And the following set of credentials is entered in the login form:
      | <username> |
      | <password> |
    When the "logInButton" button from "LoginPopupPage" is clicked
    Then the following error messages are displayed:
      | User does not exist. |
    Examples:
      | attribute | username               | password |
      | username  | invalidEmail@gmail.com | Any      |
      | password  | validEmail@gmail.com   | invalid  |

  @HappyLogin
  Scenario Outline: User successfully logged in when using valid <attribute>
    Given the "https://www.demoblaze.com/" link is accessed
    And the "logInButton1" button from "HomePage" is clicked
    And the following set of credentials is entered in the login form:
      | <username> |
      | <password> |
    When the "logInButton" button from "LoginPopupPage" is clicked
    Then the "Welcome <username>" keyword is displayed
    Examples:
      | attribute | username               | password |
      | username  | Elena_1979             | Test     |

