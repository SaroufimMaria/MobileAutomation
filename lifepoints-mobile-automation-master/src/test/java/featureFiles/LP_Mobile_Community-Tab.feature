@CommunityPage
Feature: Community Tab
  As a panelist, I should have access to a community page, in order to find general news.

  Scenario: Panelist can access the Community tab
    Given a signed in panelist
    When panelist clicks on the community tab
    Then panelist should be redirected to the "community" screen

  Scenario: Panelist can access the community button from the dashboard's "take a look around" and "finding you new surveys" cards
    Given panelist is on the "dashboard" screen
    And panelist has no surveys
    When panelist clicks on the "Visit Community" button of the "finding you new surveys" card
    Then panelist will be redirected to the "Community" screen

  @Smoke
  Scenario: Panelist can filter which cards to display
    Given panelist on the "Community" tab
    When panelist selects an option from the "Show All" filter
    Then only the cards related to that filter will be displayed

  @Smoke
  Scenario: Panelist can access any card on the community tab
    Given panelist on the "Community" screen
    When panelist clicks on a card
    Then panelist is redirected to the card details