@ResendDOI
Feature: Resend Verification Email
  As a panelist with an unverified account, I want to get another email in order to verify my account.

  Scenario: Panelist signing in with unverified email gets the resend email popup
    Given panelist on the "sign-in screen
    And panelist enters credentials of an unverified account
    When panelist clicks the sign in button
    Then panelist gets the resend email popup

  Scenario: Panelist enters his email in the resend email popup gets a confirmation message
    Given panelist sings in with an unverified account
    And panelist enters his email in the resend email address field
    When panelist clicks the submit button
    Then panelist gets a confirmation popup

  @Smoke @Deeplink
  Scenario: Panelist successfully verifies his account using the newly sent verification email
    Given panelist requests a new verification email
    When panelist clicks the newly received verification email
    Then panelist's account is verified
    And panelist is automatically logged in to the app

  Scenario Outline: Panelist enters an invalid email address
    Given panelist is on the "resend email" screen
    And panelist enters an “<invalid_email_address>” email
    When panelist clicks on the Submit button
    Then panelist will get error message "<error_message>"

    Examples:
      | invalid_email_address         | error_message                                                                                  |
      | empty                         | Please enter a valid email address. For example john_doe@email.com.                            |
      | invalid format                | Please enter a valid email address. For example john_doe@email.com.                            |
      | nonexistent                   | We’re Sorry. We couldn’t find that email in our records. Please try again.                     |
      | existing verified email       | Please choose another email address.                                                           |
      | More than 50 characters       | Your email address is too long. Please enter a valid email address with maximum 50 characters. |