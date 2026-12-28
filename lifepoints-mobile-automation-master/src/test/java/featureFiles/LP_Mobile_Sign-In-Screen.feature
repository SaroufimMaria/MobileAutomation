@SignIn
Feature: Sign In Screen
  As a panelist, I should be able to access the sign in screen, in order to login to my account

  Scenario: Panelist closes the sign-in screen
    Given panelist on the sign in screen
    When panelist closes the screen
    Then panelist will be redirected to the sign up page

  @Smoke
  Scenario: Panelist who is on the sign in screen and enters valid credentials should login successfully
    Given panelist is on the "sign in" screen
    And panelist enters valid credentials
    When panelist clicks on the Sign In button
    Then panelist will be redirected to the dashboard

  Scenario Outline: Panelist who enters invalid email or password format should get an error
    Given panelist is on the "sign in" screen
    And panelist enters "<text>" in the "<parameter>" field
    When panelist clicks on the sign in button
    Then panelist will get the "<error>" error message under the "<parameter>" field

    Examples:
      | text                          | parameter     | error                                                                                          |
      | empty                         | email address | Please enter a valid email address. For example john_doe@email.com                             |
      | Invalid Email Format          | email address | Please enter a valid email address. For example john_doe@email.com                             |
      | More than 50 characters       | email address | Your email address is too long. Please enter a valid email address with maximum 50 characters. |
      | empty                         | password      | Password is required. Please enter a password.                                                 |

  @Smoke
  Scenario: Panelist enters a non-existing email address gets a login failed popup
    Given panelist on the "sign in" screen
    * panelist enters a non-existing email address
    * panelist enters any password
    When panelist clicks on the sign in button
    Then panelist will get a "login failed" popup

  Scenario: Panelist enters valid email but invalid password gets an error
    Given panelist on the "sign in" screen
    * panelist enters a valid email address
    * panelist enters an invalid password
    When panelist clicks on the sign in button
    Then panelist will get a "login failed" popup window

  Scenario: Panelist clicks on the forgot password button should be redirected to the forgot password screen
    Given panelist on the "sign-in" screen
    When panelist clicks on the forgot password button
    Then panelist will be redirected to the "forgot password" screen

  Scenario: Panelist who gets the login failed popup window should be able to try again
    Given panelist gets the "login failed" popup window
    When panelist clicks on the try again button
    Then the window will dismiss

  Scenario: When panelist clicks on the forgot password button of the login failed popup, the forgot password screen will show
    Given panelist gets the "login failed" popup window
    When panelist clicks on the forgot password button
    Then panelist will be redirected to the "forgot password" screen

  Scenario: When panelist clicks on the sign up button, the sign up screen will show
    Given panelist is on the "sign in" screen
    When panelist clicks on the sign-up button
    Then panelist will be redirected to the "sign-up" screen

  Scenario: When panelist clicks on the report a problem button, the help center webview will open
    Given panelist is on the "sign in" screen
    When panelist clicks on the report a problem button
    Then panelist will be redirected to the "help center" webview

  Scenario: When panelist clicks on the contact us button of the membership cancelled popup window, the help center webview will open
    Given panelist gets the membership cancelled popup
    When panelist clicks on the contact us button
    Then the help center webview will open

  Scenario: When panelist clicks on the ok button of the membership cancelled popup, the window will dismiss
    Given panelist gets the membership cancelled popup
    When panelist clicks on the ok button
    Then the popup will dismiss
