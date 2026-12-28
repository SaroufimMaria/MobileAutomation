@ImageReader @ManualTesting
Feature: Image tags for screen reader

  As a panelist with difficulty in reading due to vision impairment, when I click on an image
  I want a description of the image to be read out to me
  So that I know what I'm clicking on

  Background:
    Given panelist with the VoiceOver or TalkBack accessibility ON

  Scenario: Panelist launching the app should hear the loader and splash screen tags description
    When panelist opens the app
    Then panelist should hear the pre-loader tag "LifePoints Logo"
    And panelist should hear the splash screen tag "LifePoints Logo"

  Scenario: Panelist on the signup page clicks on the first carousel image
    And panelist is on the signup page
    When panelist clicks on the first carousel image
    Then panelist should hear "Woman with a laptop and a dog icon"

  Scenario: Panelist on the signup page clicks on the second carousel image
    And panelist is on the signup page
    And panelist swipes to the second carousel
    When panelist clicks on the Take Surveys carousel image
    Then panelist should hear "Person on bench chatting on the phone icon"

  Scenario: Panelist on the signup page clicks on the third carousel image
    And panelist is on the signup page
    And panelist swipes to the third screen
    When panelist clicks on the Get Rewarded carousel image
    Then panelist should hear "Man on a sofa with a laptop and a cat icon"

  Scenario: Panelist on the signin page clicks on the LifePoints logo
    And panelist is on the signin page
    When panelist clicks on the LifePoints Logo
    Then panelist should hear "LifePoints Logo"

  Scenario: Panelist clicks on the icon of the "All Set!" popup of the forgot password
    And panelist requests to change the password
    When panelist gets the All Set! popup message
    And panelist clicks on the icon of the popup window
    Then panelist should hear "Forgot password email sent to inbox"

  Scenario: Panelist clicks on the loader while logging in
    Given panelist logging in
    And panelist sees the loader
    When panelist clicks on the loader
    Then panelist should hear "LifePoints Logo"

  Scenario: Panelist clicks on the loader while navigating to the rewards page
    Given panelist on the dashboard
    And panelist clicks the rewards tab
    And panelist sees the loader
    When panelist clicks on the loader
    Then panelist should hear "LifePoints Logo"

  Scenario: Panelist clicks on the profile icon
    Given panelist is on the dashboard
    When panelist clicks on the profile icon
    Then panelist should hear "Account profile picture in a circle, click icon to account settings"

  Scenario: Panelist clicks the My profiler icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the My profiler icon
    Then panelist should hear "Account profile picture in a circle, click icon to account settings"

  Scenario: Panelist clicks the Data Usage & Preferences icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the Data Usage & Preferences icon
    Then panelist should hear "Gray and white circle, click icon to preferred data settings"

  Scenario: Panelist clicks the Sign Out icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the Sign-out icon
    Then panelist should hear "Exit door with arrow, click icon to sign out"

  Scenario: Panelist clicks the facebook icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the Facebook icon
    Then panelist should hear "Facebook icon, click button to follow LifePoints"

  Scenario: Panelist clicks the twitter icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the Twitter icon
    Then panelist should hear "Twitter icon, click button to follow LifePoints"

  Scenario: Panelist clicks the instagram icon in the navigation drawer
    And panelist opens the navigation drawer
    When panelist clicks on the Instagram icon
    Then panelist should hear "Instagram icon, click button to follow LifePoints"

  Scenario: Panelist clicks on the survey icon in the tab bar
    And panelist is on the dashboard
    When panelist clicks on the survey icon in the tab bar
    Then panelist should hear "Clipboard with check mark, click icon to take surveys"

  Scenario: Panelist clicks on the rewards icon in the tab bar
    And panelist is on the dashboard
    When panelist clicks on the rewards icon in the tab bar
    Then panelist should hear "Gift box with ribbon, click icon to redeem rewards"

  Scenario: Panelist clicks on the community icon in the tab bar
    And panelist is on the dashboard
    When panelist clicks on the community icon in the tab bar
    Then panelist should hear "People standing together, click icon to visit community"

  Scenario: Panelist clicks on the help icon in the tab bar
    And panelist is on the dashboard
    When panelist clicks on the help icon in the tab bar
    Then panelist should hear "Question mark in a circle, click icon to get help and support"

  Scenario: Panelist is logged in with a dashboard full of surveys, clicks on a top survey star icon
    Given panelist is on the dashboard full of surveys
    When panelist clicks on a top survey star icon
    Then panelist should hear "Star icon blue, top survey opportunities available"

  Scenario: Panelist is logged in with a dashboard full of surveys, clicks on an ongoing survey icon
    Given panelist is on the dashboard full of surveys
    When panelist clicks on an ongoing survey icon
    Then panelist should hear "Auto re-new icon pink, survey opportunities in progress"

  Scenario: Panelist with no surveys on the dashboard clicks on the "New Surveys Coming Soon" icon
    Given panelist is on a dashboard with no surveys
    When panelist clicks on the New Surveys Coming Soon card icon
    Then panelist should hear "Person on bench chatting on the phone icon"

  Scenario: Panelist is logged in with an invalid PsReason clicks on the "New Surveys Coming Soon" icon
    Given panelist with invalid psReason on the dashboard
    When panelist clicks on the New Surveys Coming Soon card icon
    Then panelist should hear "Person on bench chatting on the phone icon"

  Scenario: Panelist clicks on the health profiler icon
    Given panelist is on the dashboard
    When panelist clicks on the health profiler icon
    Then panelist should hear "Clipboard with orange health cross icon, click to update health profile"

  Scenario: Panelist clicks on the endless profiler icon
    Given panelist is on the dashboard
    When panelist clicks on the endless profiler icon
    Then panelist should hear "Account info profile card icon, click to update member profile"

  Scenario: Panelist clicks on the endless profiler end message icon
    Given panelist finishes the endless profiler
    And panelist gets the survey end message
    When panelist clicks on the icon of the survey end message
    Then panelist should hear "LifePoints logo and pink gift card icon"

  Scenario: Panelist clicks the health profiler end message icon
    Given panelist finishes the health profiler
    And panelist gets the survey end message
    When panelist clicks on the icon of the survey end message
    Then panelist should hear "LifePoints logo and pink gift card icon"

  Scenario: Panelist clicks on the survey end message icon
    Given panelist finishes a survey
    And panelist gets the survey end message
    When panelist clicks on the icon of the survey end message
    Then panelist should hear "LifePoints logo and pink gift card icon"

  Scenario: Panelist clicks on the icon of a closed survey end message
    Given panelist takes a closed survey
    And panelist gets the "Thank You for Starting This Survey" end message
    When panelist clicks on the icon
    Then panelist should hear "Two people using green clipboard with checklist - survey finished icon"

  Scenario: Panelist clicks on the icon of a survey end message which has been started but got closed after a while
    Given panelist takes a while to finish a survey
    And panelist gets the "This Survey is Closed Now" end message
    When panelist clicks on the icon
    Then panelist should hear "LifePoints logo and pink gift card icon"

  Scenario: Panelist clicks on the quick poll icon
    Given panelist on a quick poll screen
    When panelist clicks on the icon
    Then panelist should hear "Two clipboards with check mark and clock icon"

  Scenario: Panelist clicks on the quick poll end message icon
    Given panelist completes a quick poll
    When panelist clicks on the quick poll end message icon
    Then panelist should hear "LifePoints logo and pink gift card icon"

  Scenario: Panelist clicks the browse rewards image in Rewards tab
    Given panelist is on the rewards tab
    When panelist clicks on the image
    Then panelist should hear "Three women celebrating, redeem points for rewards"

  Scenario: Panelist clicks on the LifePoints log of the change email success message
    Given panelist changes email
    And panelist receives the "All Set!" success message
    When panelist clicks on the LifePoints logo
    Then panelist should hear "LifePoints Logo"