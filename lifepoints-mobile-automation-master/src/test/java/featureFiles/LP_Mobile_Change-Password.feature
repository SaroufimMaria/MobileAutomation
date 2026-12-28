@ChangePassword
Feature: Change Account's Password
  As a panelist, I should be able to change my password from my account

  Background:
    Given panelist is in the "change password" screen of the edit my profile section

  Scenario Outline: Panelist enters invalid current password, should get an error
    Given panelist enters "<password>" as the current password
    When panelist clicks on the save icon
    Then panelist will see "<error>" error message under the current password field

    Examples:
      | password | error                                          |
      | empty    | Password is required. Please enter a password. |
      | invalid  | Invalid password                               |

  @Smoke
  Scenario Outline: Panelist enters invalid new passwords, should get an error
    Given panelist enters the valid current password
    * panelist enters "<new>" as the new password
    * panelist enters "<confirm>" as the confirmed password
    When panelist clicks on the save icon
    Then panelist will see "<pwd_error>" error under the new password field
    And panelist will see "<conf_error>" error under the new confirm password field

    Examples:
      | new                | confirm                       | pwd_error                                      | conf_error                                               |
      | empty              | empty                         | Password is required. Please enter a password. | Password is required. Please enter a password.           |
      | valid new password | invalid new password          | Invalid Password                               | Invalid Password                                         |
      | invalid regex      | invalid regex                 | Invalid Password                               | The password you entered do not match. Please try again. |
      | short              | same short password           | The password is too short! Please try again.   | The password is too short! Please try again.             |
      | long               | same long password            | The password is too long! Please try again.    | The password is too long! Please try again.              |
      | invalid regex      | empty                         | Invalid Password                               | The password you entered do not match. Please try again. |
      | valid new password | anything but the new password |                                                | The password you entered do not match. Please try again. |

  @Smoke
  Scenario: Panelist enters valid information, receives a successful message
    Given panelist enters the valid actual password
    * panelist enters a new valid password
    * panelist re-enters the same new password to confirm it
    When panelist clicks on the save icon
    Then panelist will get the success popup message
    And panelist will get redirected to the "my profile" screen

  Scenario: Panelist who logs in with the old password should get en error message
    Given panelist changed the password
    * panelist on the sign-in screen
    * panelist enters the valid email address
    * panelist enters the old password
    When panelist clicks on the sign in button
    Then panelist gets a "login failed" popup message

  Scenario: Panelist should be able to login with the newly changed password
    Given panelist changed the password
    * panelist on the sign-in screen
    * panelist enters the valid email address
    * panelist enters the new valid password
    When panelist clicks on the sign in button
    Then panelist will be redirected to the dashboard of the account