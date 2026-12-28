@EnjoyingLifepoints
Feature: Enjoying LifePoints
  We need to drive more ratings to the LifePoints app on Google and Apple stores, so we're adding an "Enjoying LifePoints" page
  after the SSQ screen to get users' opinions, thumbs up/down, and redirect them to the app stores for ratings.

  Rule: Switch is disabled
    Scenario: Enjoying LifePoints prompt won't show after the SSQ
      Given the Enjoying LifePoints switch is OFF
      When I submit the SSQ
      Then the Enjoying LifePoints prompt won't popup
      And I am redirected to the dashboard page

  Rule: The switch is enabled with parameters set to: "enabled":true,"wait_time_after_rate":10,"wait_time_after_skip":2,"max_setting":5
    Background:
      Given I successfully submit the SSQ

    @Smoke
    Scenario: Enjoying LifePoints prompt will show after the SSQ
      Then Enjoying LifePoints prompt will pop up
      And a thumbs up button showing to like the app
      And a thumbs down button showing to dislike the app

    Scenario: Panelist closes the Enjoying LifePoints prompt
      Given the Enjoying LifePoints prompt is displayed
      When I close popup
      Then I am redirected to the dashboard page

    Scenario: Panelist hits the thumbs up button
      Given the Enjoying LifePoints prompt is displayed
      When I click the thumbs up button
      Then I am redirected to the "We're glad you're enjoying LifePoints" screen
      And I can see a "RATE LIFEPOINTS" button to rate the app
      And I can see a "MAYBE LATER" button to skip the rating

    Scenario: Panelist hits thumbs up then closes the prompt
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs up button
      When I click on the close "x" button
      Then I am redirected to the dashboard

    @Smoke
    Scenario: Panelist hits thumbs up then rates the app
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs up button
      When I click on the "RATE LIFEPOINTS" button
      Then I am redirected to App/Google store
      And I can rate the app by giving stars
      And I can leave a text review

    @Smoke
    Scenario: Panelist hits thumbs up then maybe later
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs up button
      When I click on the "MAYBE LATER" button
      Then I am redirected to the dashboard

    Scenario: Panelist hits the thumbs down button
      Given the Enjoying LifePoints prompt is displayed
      When I click the thumbs down button
      Then I am redirected to the "We're sorry you're not having a great time" screen
      And I can see a "HELP CENTER" button to get in tough
      And I can see a "MAYBE LATER" button to skip the rating

    Scenario: Panelist hits thumbs down then closes the prompt
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs down button
      When I click on the close "x" button
      Then I am redirected to the dashboard

    @Smoke
    Scenario: Panelist hits thumbs down then asks for help
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs down button
      When I click on the "HELP CENTER" button
      Then I am redirected to Help tab of the app

    Scenario: Panelist hits thumbs up then maybe later
      Given the Enjoying LifePoints prompt is displayed
      And I click the thumbs down button
      When I click on the "MAYBE LATER" button
      Then I am redirected to the dashboard

    Scenario: Panelist rating the app sees the prompt after 10 days
      Given the Enjoying LifePoints prompt is displayed
      And I click thumbs up button
      When I click "RATE LIFEPOINTS"
      Then the Enjoying LifePoints prompt will show again after 10 days

    Scenario Outline: Panelist choosing "maybe later" sees the prompt after 2 days
      Given the Enjoying LifePoints prompt is displayed
      And I click <thumbs> button
      When I click "MAYBE LATER"
      Then the Enjoying LifePoints prompt will show again after 2 days
      Examples:
        | thumbs      |
        | thumbs up   |
        | thumbs down |

    Scenario: Panelist sees the Enjoying LifePoints prompt a maximum of 5 times
      Given the Enjoying LifePoints prompt is displayed for the fifth time
      When I answer the SSQ for the 6th time
      Then the Enjoying LifePoints prompt will stop showing
      And I'm redirected to the dashboard page