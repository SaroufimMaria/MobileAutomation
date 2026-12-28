@ForgotPassword
Feature: Forgot Password
  As a panelist who forgot the password of my account, I need to be able to reset my password, in oder to regain access

  Scenario Outline: Panelist enters wrong data in the email address textbox gets an error message
    Given panelist on the "forgot password" screen
    And panelist enters "<email>" email address
    When panelist clicks on the reset password button
    Then panelist will get the "<error>" error message

    Examples:
      | email                         | error                                                                                          |
      | empty email                   | Please enter a valid email address. For example john_doe@email.com                             |
      | test                          | Please enter a valid email address. For example john_doe@email.com                             |
      | test@g.commmmmm               | We're sorry. We couldn't find that email in our records. Please try again                      |
      | unverified email              | We're sorry. We couldn't find that email in our records. Please try again                      |
      | More than 50 characters       | Your email address is too long. Please enter a valid email address with maximum 50 characters. |

  Scenario: Panelist should be able to report a problem on the forgot password screen
    Given panelist on the forgot password screen
    When panelist clicks on the report a problem link
    Then panelist will be redirected to the "Help center" screen

  @Smoke
  Scenario: Panelist enters valid email address receives an email to reset the password
    Given panelist on the "forgot password" screen
    And panelist enters a valid email address
    When panelist clicks on the "rest password" button
    Then panelist will see an "All Set!" popup window
    And panelist will receive an email to reset password

  @Smoke @DeepLink
  Scenario: Panelist clicks the reset link, should be redirected to the reset password screen
    Given panelist receives the reset password email
    When panelist clicks the reset password deeplink
    Then the LifePoints app will launch on the reset password screen

  @Smoke
  Scenario Outline: When panelist uses incorrect passwords formats on the reset password screen, an error will show
    Given panelist is on the "reset password" screen
    * panelist enters the password "<password>"
    * panelist enters the confirm password "<conf_password>"
    When panelist clicks on the submit button
    Then panelist will get error message <msg1> under the new password
    And panelist will get error message <msg2> under the confirm password

    Examples:
      | password           | conf_password               | msg1                                           | msg2                                                      |
      | empty              | empty                       | Password is required. Please enter a password. | Password is required. Please enter a password.            |
      | short              | anyhting                    | The password is too short! Please try again    | The passwords you entered do not match. Please try again  |
      | long               | anyhting                    | The password is too long! Please try again     | The passwords you entered do not match. Please try again  |
      | Invalid regex      | same as password            | Invalid Password                               | Invalid Password                                          |
      | Invalid regex      | empty                       | Invalid Password                               | The passwords you entered do not match. Please try again  |
      | Invalid regex      | not matching password       | Invalid Password                               | The passwords you entered do not match. Please try again  |
      | Valid new password | empty                       |                                                | The passwords you entered do not match. Please try again. |
      | Valid new password | not matching valid password |                                                | The passwords you entered do not match. Please try again. |
      | empty              | Valid new password          | Password is required. Please enter a password. | The passwords you entered do not match. Please try again. |

  @Smoke
  Scenario: When panelist uses valid and identical passwords in the reset password screen, the password will be successfully changed
    Given panelist on the "reset password" screen
    * panelist fills a valid password
    * panelist fills a valid confirm password
    When panelist clicks on the submit button
    Then panelist will get the success popup message
    And panelist will be redirected to the sign-in screen

  Scenario: Panelist should be able to login with the reset password
    Given panelist resets the password
    When panelist signs in with the reset password
    Then panelist will be redirected to the dashboard screen

  Scenario: Panelist shouldn't be able to login with the old password after resetting it
    Given panelist resets the password
    When panelist signs in using the old password
    Then panelist will get the "Failed to login" popup

  Scenario: Panelist should be able to report a problem on the reset password screen
    Given panelist on the reset password screen
    When panelist clicks on the report a problem link
    Then panelist will be redirected to the "Help center" screen