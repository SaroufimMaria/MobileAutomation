@ChangeEmail
Feature: Change Email
  As a panelist with existing account, I should be able to change my email to another personal email I own given that
  the latter doesn't exist in the panel I'm working on.

  @Navigation
  Scenario: Panelist clicks the back arrow
    Given panelist on the change email screen
    When panelist clicks the back arrow
    Then panelist will be redirected to my profile page

  @FailScenario
  Scenario Outline: Panelist provides incorrect credentials and save
    Given panelist on the change email screen
    And the password field value is "<password-value>"
    And the new email field value is "<email-value>"
    When panelist clicks the save button
    Then error message "<password-error-message>" will show under the password field
    And error message "<email-error-message>" will show under the email field
    Examples:
      | password-value               | email-value                                 | password-error-message                         | email-error-message                                                                            |
      |                              | Valid Non-Existing Email                    | Password is required. Please enter a password. |                                                                                                |
      | Invalid password             | Valid Non-Existing Email                    | Invalid Password                               |                                                                                                |
      | Short Password               | Valid Non-Existing Email                    | The password is too short! Please try again.   |                                                                                                |
      | More then 20 characters long | Valid Non-Existing Email                    | The password is too long! Please try again.    |                                                                                                |
      | Valid Password               |                                             |                                                | Please enter a valid email address. For example john_doe@email.com                             |
      | Valid Password               | Incorrect Email Format                      |                                                | Please enter a valid email address. For example john_doe@email.com                             |
      | Valid Password               | Existing Email                              |                                                | Please choose another email address.                                                           |
      | Valid Password               | More than 50 characters long                |                                                | Your email address is too long. Please enter a valid email address with maximum 50 characters. |
      | Valid Password               | Invalid Email With 4 Characters Domain Name |                                                | Email is not valid. Please try with a valid email address                                      |
      |                              |                                             | Password is required. Please enter a password. | Please enter a valid email address. For example john_doe@email.com.                            |
      | Valid Password               | An unsubscribed email account               |                                                | Please choose another email address.                                                           |
      | Valid Password               | Same email address used to login            |                                                | Please choose another email address.                                                                   |

  @Smoke @SuccessScenario
  Scenario: Panelist provides correct password and new email address without verifying his new email
    Given panelist on the change email screen
    And panelist entered a correct password in the password field
    And panelist entered a correct email in the email field
    When panelist clicks the save button
    Then a confirmation pop up will show
    """
    ALL SET!
    Please check you inbox to confirm your email address change request.
    Thank you for updating your information.
    As a security measure, we require that you confirm your request to change your email address by clicking on the link that has been sent to you in your old email address.
    If no email is received, or if you have any questions or concerns regarding this issue, please do not hesitate to contact us.
    """
    And panelist is redirected to my profile page once he dismisses the popup
    And panelist's old email still shows on my profile page

  @Smoke @Deeplink
  Scenario: Panelist changes and verifies his new email while logged in
    Given panelist is logged in the app
    * panelist changed his email
    * panelist received the verification email
    When panelist clicks on the change email deeplink
    Then the app will launch
    And a congratulation message will show
    And panelist will be redirected to the dashboard upon clicking ok

  @Deeplink
  Scenario: Panelist verifies his new email while logged out
    Given panelist received the change email verification email
    And panelist logged out from the app
    And the app is killed
    When panelist clicks on the change email deeplink
    Then the app will launch
    And a congratulation message will show
    And panelist will be redirected to the dashboard upon clicking the message's ok button

  @Smoke
  Scenario: Panelist sign in with the new email
    Given panelist email address is changed
    When panelist logs in with the new email address
    Then panelist is redirected to the dashboard page

  Scenario: Panelist sign in with a changed email
    Given panelist email address is changed
    When panelist logs in with the old email address
    Then an error message pops up "LOGIN FAILED Your membership was cancelled. Please contact us if you have any questions."

  Scenario: Panelist registers with the old email account
    Given panelist email address is changed
    When panelist registers with the old email
    Then an error message is returned "ERROR MESSAGE Sorry! Looks like something went wrong on our end. Please try again later, and if the problem persists, contact our help desk"

  @Deeplink
  Scenario: Panelist changes email again back to his old email
    Given panelist email address changed from email1 to email2
    And panelist is logged in with email2
    When panelist changes email2 back to email1
    And confirms his new email1 address
    Then panelist can login with email1
    But can't login with email2

  @Deeplink
  Scenario: Panelist changes his email twice in a row
    Given panelist changes his email without confirming it
    And panelist changes his email for a second time
    When panelist confirms his second email
    Then panelist can login with his verified email
    But can't login with the unverified email