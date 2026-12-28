@Dashboard
Feature: Account's survey page or dashboard
  As a panelist, I should have access to surveys, quick polls and profilers to be able to take them and get more points

  Scenario: Panelist who has a PsReason of 201 should not see surveys on the survey tab
    Given panelist with a PsReason of 201 using the app
    When panelist clicks on the surveys tab
    Then panelist has an empty dashboard with a "You have no surveys available" card displayed

  Scenario Outline: Panelist who has a valid PsReasons but without surveys displayed on the dashboard can see up to two cards
    Given panelist with a valid PsReason using the app
    * panelist has no surveys on the dashboard
    * panelist has the <profiler>
    When panelist clicks on the survey tab
    Then panelist should see the <card> card displayed on the dashboard

    Examples:
      | profiler               | card                                                      |
      | endless                | "We're finding you new surveys"                           |
      | health                 | "Let's get warmed up"                                     |
      | endless and the health | "We're finding you new surveys" and "Let's get warmed up" |

  Scenario: Panelist with a PsReason of 501 shouldn't see surveys on the dashboard
    Given panelist with a PsReason of 501 using the app
    When panelist clicks on the surveys tab
    Then panelist should get redirected to the dashboard with no surveys displayed

  Scenario: Panelist who can see surveys on the dashboard can take them
    Given panelist on the survey tab page
    And panelist sees surveys displayed
    When panelist clicks on a survey
    Then panelist should see the survey open

  Scenario: Panelist who starts a survey should see a survey end message when he finish it
    Given panelist clicks on a survey
    And panelist starts answering the questions
    When panelist answers the last question
    Then panelist should get a survey end message

  @Smoke
  Scenario: Panelist who finishes a survey should get the points added to his balance
    Given panelist starts an x-points survey
    When panelist completes the survey
    And panelist clicks the "Keep Contributing" button
    Then panelist will be redirected to the dashboard screen
    And the survey will be removed from the dashboard
    And the balance will be increased by x points

  Scenario: Panelist clicks on the "When will I receive my LifePoints?" link should be redirected to the Help center
    Given panelists gets a survey end message
    And amount of rewarded points is displayed
    When panelist clicks on the "When will I receive my LifePoints?" link
    Then panelist will be redirected to the help center

  @Smoke
  Scenario: Panelist who starts a survey without completing it should not get rewarded any points
    Given panelist starts a survey
    When panelist closes the survey before reaching the end message window
    Then the unfinished survey will be seen under the ongoing surveys
    And the balance should remain unchanged

  @Smoke
  Scenario: While taking a survey and enough responses have been submitted, the survey status is automatically set to QuotaFull and no points will be awarded
    Given panelist starts a survey
    * survey expected number of responses have been reached
    * survey status is automatically set to QuotaFull
    When panelist clicks the next button on the current question screen
    Then the "Thank you for starting this survey" end message will show
    * the keep contributing button is present
    * no number of points will be displayed

  @Smoke
  Scenario: While taking a survey and panelist did not match the survey criteria, the survey status is automatically set to EarlyScreenOut and no points will be awarded
    Given panelist starts a survey
    * panelist did not match the survey criteria
    * survey status is automatically set to EarlyScreenOut
    When panelist clicks the next button on the current question screen
    Then the "Thanks For Participating" end message will show
    * the keep contributing button is present
    * no number of points will be displayed

  Scenario: Panelist should be informed of the number of points needed to be able to redeem
    Given panelist with no enough points to redeem
    When panelist clicks on the surveys tab
    Then panelist should see "Collect X More to redeem Y$" message displayed on the tracker

  Scenario Outline: Panelist with no enough points should not be able to use the redeem button
    Given panelist with no enough points to redeem
    When panelist clicks on the <screen> tab
    Then the redeem button should be <action>

    Examples:
      | screen    | action   |
      | dashboard | hidden   |
      | rewards   | disabled |

  Scenario: Panelist with enough points should be able to see the rewards screen
    Given panelist on the surveys tab
    And panelist sees the redeem button on the tracker
    When panelist clicks the redeem button
    Then panelist should be redirected to the rewards screen

  Scenario Outline: When we redeem a reward, the panelist's balance should be decreased
    Given panelist redeems an x-points reward
    When panelist goes to the <screen> screen
    Then the balance will be decreased by X points

    Examples:
      | screen    |
      | dashboard |
      | rewards   |

  Scenario: Panelist should be able to take a quick poll and earn points
    Given panelist completes a quick poll
    When panelist closes the quick poll end message
    Then the panelist's balance will be increased by one point

  Scenario: Panelist should be able to close a quick poll
    Given panelist gets a quick poll
    When panelist clicks on the x button
    Then the quick poll will be dismissed
    And the panelist's balance should remain unchanged