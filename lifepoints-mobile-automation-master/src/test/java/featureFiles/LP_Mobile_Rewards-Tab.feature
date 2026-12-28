@RewardsPage
Feature: Rewards Tab
  As a panelist, I should be able to browse rewards in order to redeem my LifePoints

  Scenario: Panelist should be able to access the rewards tab from anywhere in the app
    Given a signed in panelist
    When panelist clicks on the rewards tab
    Then panelist should be redirected to the rewards screen

  @Redeem
  Scenario: Panelist with enough balance should have the redeem button enabled
    Given panelist is on the rewards screen
    And panelist has the required balance
    When panelist clicks on the redeem button
    Then panelist will be redirected to the redemption page

  Scenario: When panelist hits the browse rewards link, the redemption page should open
    Given panelist is on the "rewards" screen
    When panelist clicks on the browse rewards button
    Then panelist will be redirected to the redemption page

  Scenario: Panelist should be able to redeem rewards
    Given panelist has the required balance
    * panelist goes to the "redemption" page
    * panelist selects an X-points product
    When panelist confirms the choice
    Then panelist will be redirected to the rewards screen
    * the LifePoints balance on the rewards screen will decrease by X points
    * panelist will get an email to confirm the redemption

  Scenario: When panelist clicks on the "how can we help you?" button, the help center should open
    Given panelist on the "rewards" screen
    When panelist clicks on the "how can we help you?" button
    Then the "help center" tab will open

  Scenario: Panelist on the rewards screen should be able to see the account's activities
    Given panelist completes the first profiler
    * panelist completes surveys
    * panelist completes some "More about you" questions
    * panelist answers quick polls
    When panelist clicks on the "rewards" tab
    Then panelist will see all the activities sorted from newest to oldest

  Scenario Outline: When panelist selects a filter in the activity history, only the related items should be displayed
    Given panelist is on the "rewards" screen
    And panelist scrolls down to "Your History" section
    When panelist selects the "<filter>" filter
    Then panelist will see <results> displayed

    Examples:
      | filter      | results                                         |
      | All surveys | all the activities sorted from newest to oldest |
      | Surveys     | only surveys sorted from newest to oldest       |
      | Redeemed    | only the redeemed rewards from newest to oldest |
      | Oldest Date | all the activities sorted from oldest to newest |
      | Newest Date | all the activities sorted from newest to oldest |

  Scenario: When the rewards page is refreshed, the activity filter should be reset
    Given panelist on the "rewards" screen
    And panelist selects a filter under "Your History" section
    When panelist refreshes the page
    Then the filter is reset to "All Surveys"

  Scenario: Panelist can go to the top of the screen using the arrow
    Given panelist on the "rewards" screen
    And panelist scrolls down to the bottom of the page
    When panelist clicks on the arrow
    Then the page will scroll to the top