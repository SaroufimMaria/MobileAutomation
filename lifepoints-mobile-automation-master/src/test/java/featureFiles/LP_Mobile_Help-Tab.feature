@HelpCenter
Feature: Help Center
  As a panelist, I should have a help center in order to ask my questions, submit a request, and search for information

  @Smoke
  Scenario: Panelist should be able to access the help tab from anywhere in the app
    Given a signed in panelist
    When panelist clicks on the help tab
    Then panelist should be redirected to the "help center" screen

  Scenario: Panelist should be able to change the language of the help center
    Given panelist on the "help center" screen
    When panelist selects another language
    Then the help center content will change language

  Scenario: When the help center language is changed, the rest of the app should remain in the main language
    Given panelist changes the language on the "help center" screen
    When panelist navigates to another screen
    Then panelist will see the screen's content in the initial language

  Scenario Outline: Links in the help center should take us to the correct link content
    Given panelist is on the "help center" screen
    When panelist clicks on the "<link>" link
    Then panelist will be redirected to the "<link>" content

    Examples:
      | link         |
      | About us     |
      | Registration |
      | Membership   |
      | Surveys      |
      | Points       |
      | Rewards      |
      | Privacy      |
      | Unsubscribe  |
      | My Requests  |