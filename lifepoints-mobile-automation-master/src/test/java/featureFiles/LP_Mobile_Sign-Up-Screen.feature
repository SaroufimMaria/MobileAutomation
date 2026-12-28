@SignUp
Feature: Sign Up Screen
  As a panelist, I should see the sign up screen when I launch the app in order to sign in or create an account

  Scenario: The sign up screen is the first page to show on app launch
    Given panelist is signed out
    When panelist launches the app
    Then the sign up screen will show

  Scenario: When panelist clicks on the sign in button, the sign in screen will open
    Given on the sign up screen
    When panelist clicks on the sign in button
    Then the "sign in" screen will show

  Scenario Outline: When panelist signs up with an invalid email address, an error message should show
    Given panelist on the sign up screen
    When panelist enters "<email>" in the email address field
    Then panelist should get the "<error>" error message

    Examples:
      | email                         | error                                                                                          |
      | empty                         | Please enter a valid email address. For example john_doe@email.com.                            |
      | Test                          | Please enter a valid email address. For example john_doe@email.com.                            |
      | test @gmail.com               | Please enter a valid email address. For example john_doe@email.com.                            |
      | More than 50 characters       | Your email address is too long. Please enter a valid email address with maximum 50 characters. |

  @Smoke
  Scenario: When panelist signs up with a valid email address, the "Let's get started" screen will show
    Given panelist on the sign up screen
    And panelist enters a valid email address
    When panelist clicks on the sign up button
    Then panelist is redirected to the "Let's get started" registration screen
    And the used email address will show in the email address field

  Scenario: Panelist launches the LifePoints app using a jail-broken or rooted device
    Given panelist is using a rooted device
    When panelist launches the LifePoints app
    Then panelist should get an access denied popup message
    And panelist should not be able to continue

  @Smoke
  Scenario: Panelist launches the LifePoints app on a simulator
    Given panelist is using a simulator
    When panelist launches the LifePoints app
    Then panelist should get an access denied popup message
    And panelist should not be able to continue