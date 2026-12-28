@SurveysAvailableNotifications @ManualTesting
Feature: Surveys Available Notifications
  As a panelist, I want to be notified by email or push notification when new surveys are available.

  @EmailNotification
  Scenario: Panelist opens the "survey available" email link while on the dashboard page
    Given panelist is on the dashboard page
    And panelist receives a "survey available" invite through email
    And panelist opens the email received
    When panelist clicks the invite deeplink "lifepoints://survey-invite?panel=GB_EN&locale=en-GB"
    Then the app will be put in front on screen again
    And the dashboard refreshes showing the new surveys available

  @Smoke @Deeplink @EmailNotification
  Scenario: Panelist opens the "survey available" email link while logged in
    Given panelist is logged in the app
    And the app is killed
    And panelist receives a "survey available" invite through email
    When panelist clicks the invite deeplink "lifepoints://survey-invite?panel=GB_EN&locale=en-GB"
    Then the app will launch showing the dashboard page

  @Deeplink @EmailNotification
  Scenario: Panelist opens the "survey available" email link while logged out
    Given panelist is logged out from the app
    And the app is killed
    And panelist receives a "survey available" invite through email
    When panelist clicks the invite deeplink "lifepoints://survey-invite?panel=GB_EN&locale=en-GB"
    Then the app will launch showing the signin page

  @PushNotification
  Scenario: Panelist opens the "survey available" push notification while on the dashboard page
    Given panelist is on the dashboard page
    And panelist receives a "survey available" push notification
    When panelist clicks the notification
    Then the app will be put in front on screen again
    And the dashboard refreshes showing the new surveys available

  @Smoke @PushNotification
  Scenario: Panelist opens the "survey available" push notification while logged in
    Given panelist is logged in the app
    And the app is killed
    And panelist receives a "survey available" push notification
    When panelist clicks the notification
    Then the app will launch showing the dashboard page

  @PushNotification
  Scenario: Panelist opens the "survey available" push notification while logged out
    Given panelist is logged out from the app
    And the app is killed
    And panelist receives a "survey available" push notification
    When panelist clicks the notification
    Then the app will launch showing the signin page
