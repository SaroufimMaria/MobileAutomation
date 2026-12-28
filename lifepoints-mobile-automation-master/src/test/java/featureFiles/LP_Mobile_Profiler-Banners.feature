@ProfilerBanners
Feature: Profiler Banners
  As a panelist with existing account, I should receive one, two, or three profiler banners on top of my surveys list
  to provide more info about me and gain more points.

  Background:
    Given the first profiler is completed
    And panelist is on the dashboard screen

  @Smoke
  Scenario: Panelist answers all questions of the endless profiler banner
    Given the endless profiler banner is displayed with X points
    And panelist presses on the endless profiler banner
    And panelist answers all X number of questions
    When panelist receives the "Thank You" end message
    And clicks on the keep contributing button
    Then panelist is redirected to the dashboard
    And the endless profiler banner disappears from the dashboard
    And the points tracker increases by X points
    And a "More About You" record with X points is added under the activity history section in the rewards page

  @Smoke
  Scenario: Panelist answers few questions of the endless profiler banner
    Given the endless profiler banner is displayed with X points
    And panelist presses on the endless profiler banner
    And panelist answers only 2 questions from the survey
    When panelist clicks the x-close button of the third question page
    Then panelist is redirected to the dashboard
    And the endless profiler banner keeps showing on the dashboard with X-2 points
    And the points tracker increases by 2 points
    And a "More About You" record with 2 points is added under the activity history section in the rewards page

  Scenario: Panelist can continue answering endless profiler questions from where he left
    Given panelist answered 2 questions of the endless profiler
    And panelist quits the endless profiler from the third question
    When panelist presses on the endless profiler again
    Then endless profiler opens from the third question page
    And panelist can continue answering all the questions
    And panelist receives a success survey end message

  Scenario: Panelist loses internet while answering questions
    Given panelist on a question page of the endless profiler
    And panelist selects an answer
    And panelist loses internet connection
    When panelist presses the x-close button
    Then panelist will be redirected to the dashboard screen
    And a "no internet connectivity" error message will be displayed

  Scenario: Panelist loses internet connection before taking the endless profiler
    Given panelist is on the dashboard screen
    And panelist has no internet connection
    When panelist presses on the endless profiler banner
    Then a "no internet connectivity" error message will be displayed

  Scenario: Panelist kills and relaunches the app after answering few endless profiler questions
    Given panelist presses on the endless profiler banner
    And panelist answers some of the endless profiler questions
    When panelist kills and relaunches the app
    Then the endless profiler total number of points is kept the same

  @Android
  Scenario: Panelist presses the back button after answering few endless profiler questions
    Given panelist presses on the endless profiler banner
    And panelist answers some of the endless profiler questions
    When panelist presses the back button
    Then the endless profiler total number of points is kept the same

  Scenario: Endless profiler shows when no surveys are available but PS reason is valid
    When panelist has valid PS reason
    But no surveys are available
    Then the endless profiler banner is displayed

  Scenario: Endless profiler won't show when panelist has invalid PS reason
    When panelist has invalid PS reason
    Then the endless profiler banner isn't displayed
