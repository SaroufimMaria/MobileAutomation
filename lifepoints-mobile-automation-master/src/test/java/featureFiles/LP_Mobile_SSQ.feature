@SSQ
Feature: Survey Satisfaction Questions
  As a panelist, I should be able to provide my feedback on survey take experience by answering three Survey Satisfaction Questions (SSQ)
  every time I complete a survey. This information will be used by the business teams to evaluate respondent survey experience and
  show our customers the importance of survey design to quality of data, completion rate, etc.

  Rule: The SSQ setting is turned OFF in the panel configuration endpoint
    Scenario: Panelist completes a survey
      Given I'm a panelist taking a survey
      When I complete the survey
      Then I should be immediately redirected to the dashboard screen

  Rule: The SSQ setting is turned ON in the panel configuration endpoint and survey status isn't complete or survey is quick poll or first profiler
    Scenario: Panelist completes first profiler
      Given I'm a panelist taking first profiler survey
      When I complete the first profiler
      Then I should be redirected to the dashboard screen

    Scenario: Panelist completes quick poll
      Given I'm a panelist taking a quick poll
      When I complete the quick poll
      Then I should be redirected to the dashboard screen

    Scenario: Panelist does not complete a survey and leave it ongoing
      Given I'm a panelist taking a survey
      When I close the survey without completing it
      Then I should be redirected to the dashboard screen

    Scenario: Panelist completes a survey but survey returns status quota full
      Given I'm a panelist taking a survey
      When I complete the survey
      And the survey returns status quota full
      Then I should be redirected to the dashboard screen

    Scenario: Panelist completes a survey but survey returns status early screenout
      Given I'm a panelist taking a survey
      When I complete the survey
      And the survey returns status early screenout
      Then I should be redirected to the dashboard screen

  Rule: The SSQ setting is turned ON in the panel configuration endpoint and survey status is "complete"
    Background:
      Given I'm a panelist having completed a survey
      And the SSQ pops up

    Scenario: Panelist closes the SSQ without answering any question
      When I hit the X button
      Then I should be redirected to the dashboard screen

    Scenario: Panelist answers the "Overall was this survey ... ?" question only and clicks continue
      When I answer the "Overall was this survey ... ?" question
      Then I can't click the continue button

    Scenario: Panelist answers the "It was easy to answer the questions in this survey." question only and clicks continue
      When I answer the "It was easy to answer the questions in this survey." question
      Then I can't click the continue button

    Scenario: Panelist clicks the thumbs up button only and hits continue
      When I hit the thumbs up button
      Then I can't click the continue button

    Scenario: Panelist clicks the thumbs down button only and fills the "Can you tell us why?" field and hits continue
      When I hit the thumbs down button
      And I type text in the "Can you tell us why?" textbox
      Then I can't click the continue button

    @Smoke
    Scenario: Panelist answers two questions and clicks the continue button
      When I answer question "Overall was this survey ... ?"
      And I answer question "It was easy to answer the questions in this survey."
      Then the continue button is enabled
      And when clicked I should be redirected to the dashboard screen

    @Smoke
    Scenario: Panelist answers two questions, clicks thumbs up and hits continue
      When I answer question "Overall was this survey ... ?"
      And I answer question "It was easy to answer the questions in this survey."
      And I click the thumbs up button
      And I click the continue button
      Then I should be redirected to the dashboard screen

    Scenario: Panelist answers two questions, clicks thumbs down and hits continue
      When I answer question "Overall was this survey ... ?"
      And I answer question "It was easy to answer the questions in this survey."
      And I click the thumbs down button
      And I click the continue button
      Then I should be redirected to the dashboard screen

    @Smoke
    Scenario: Panelist answers two questions, clicks thumbs down and fills the "Can you tell us why?" field then hits continue
      When I answer question "Overall was this survey ... ?"
      And I answer question "It was easy to answer the questions in this survey."
      And I click the thumbs down button
      And type text in the "Can you tell us why?" field
      And I click the continue button
      Then I should be redirected to the dashboard screen

    Scenario: Panelist types more than 250 characters in field "Can you tell us why?"
      When I click the thumbs down button
      And type more than 250 characters in field "Can you tell us why?"
      Then the field shouldn't show the 251st character anymore

    Scenario: Panelist edits all his responses
      Given both questions are answered and collapsed
      And the thumbs up button is clicked
      When I change my previous answer to question "Overall was this survey ... ?"
      And I change my previous answer to question "It was easy to answer the questions in this survey."
      And I click the thumbs down button
      And I fill the "Can you tell us why?" field
      And I click the "Continue" button
      Then I'm successfully redirected to the dashboard screen

    Scenario: Panelist answers questions and sees the questions collapse showing only the selected answer
      When I answer question "Overall was this survey ... ?"
      And I answer question "It was easy to answer the questions in this survey."
      Then question "Overall was this survey ... ?" collapses and shows the selected answer
      And question "It was easy to answer the questions in this survey." collapses and shows the selected answer

    Scenario: Panelist submits SSQ and the submit API call fails
      Given both questions are answered
      When I submit the SSQ
      And the submit API call fails
      Then I should be redirected to the dashboard screen
