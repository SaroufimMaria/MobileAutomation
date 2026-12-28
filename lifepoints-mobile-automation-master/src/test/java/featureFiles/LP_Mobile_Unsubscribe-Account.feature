@UnsubscribeAccount
Feature: Unsubscribe account
  Panelist should be able to unsubscribe their account in order to cancel their subscription

  Scenario: Panelist is asked to confirm un-subscription
    Given panelist is on the "my profile" screen
    When panelist clicks on the cancel now button
    Then panelist will see a "Are you sure you want to cancel your membership" confirmation popup

  Scenario: Panelist decides not to cancel account should be able to login again
    Given panelist gets the unsubscribe confirmation popup
    * panelist clicks on the back button
    * panelist logs out from the account
    When panelist logs in using the same email address
    Then panelist will be redirected to the dashboard

  @Smoke
  Scenario: Panelist gets the help-us-improve screen after un-subscription
    When panelist confirms un-subscription
    Then the "Help us improve" screen will show

  Scenario: The help-us-improve submit button is disabled when no option is selected
    Given panelist on the "Help us improve" screen
    When no option is selected
    Then the submit button is disabled

  Scenario: Panelist selects reasons on the help-us-improve screen
    Given panelist on the "Help us improve" screen
    And panelist selects any reason except "other"
    When panelist clicks on the submit button
    Then the sign-in page will show

  Scenario: Panelist selects "other" on the help-us-improve screen
    Given panelist on the "Help us improve" screen
    When panelist selects the "other" option
    Then the "please specify" text box will show

  Scenario: Panelist enters text in the "please specify" text box
    Given the "please specify" text box is shown
    When panelist enters x characters
    Then the character-count should decrease by x

  Scenario: Panelist is allowed a 1000 characters in the "please specify" text box
    Given the "please specify" text box is shown
    And panelist enters 1000 characters
    When panelist continues typing
    Then no character is added

  Scenario: Panelist closes the "Help us improve" screen should be redirected to the Sign-in page
    Given panelist on the "Help us improve" screen
    When panelist clicks on the x button
    Then the sign-in page should show

  @Smoke
  Scenario: Panelist should not be able to log in with an un-subscribed account
    When panelist signs in with an un-subscribed account
    Then panelist will get a "membership cancelled" error message