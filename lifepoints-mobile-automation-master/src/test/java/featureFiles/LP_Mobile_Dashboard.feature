@Dashboard
Feature: Dashboard

  As a panelist, I need to have a dashboard screen as my landing page, in order to take surveys, banners, and quick polls

  Rule: Panelist who has not taken the first profiler cannot see surveys

    @Smoke
    Scenario: Panelist who has not taken the first profiler should not see surveys
      Given panelist has not completed the first profiler
      When panelist goes to the "dashboard" tab
      Then the first profiler will show
      And no surveys will be available

    Scenario Outline: Applying dashboard filters when first profiler is not completed
      Given panelist has not completed the first profiler
      And panelist is on the "dashboard" screen
      When panelist selects the "<filter>" filter
      Then the "Let's find surveys" banner is displayed
      * the "First things first" card is displayed
      * the "Take a look around" card is displayed

      Examples:
        | filter          |
        | All surveys     |
        | Top Surveys     |
        | Ongoing Surveys |

    Scenario: Clicking the visit community button of the "Take a look around" card
      Given panelist is on the "dashboard" screen
      And panelist sees the "Take a look around" card
      When panelist clicks on the "visit community" button
      Then panelist will be redirected to the "community" screen

    Scenario: Panelist closes the first profiler before completing it
      Given panelist opens the first profiler
      * panelist answers the first question
      * panelist proceeds to the next question
      * panelist closes the first profiler before answering the next question
      When panelist clicks on “Keep contributing”
      Then panelist will be redirected to the dashboard
      * the LPs balance will be increased by the awarded points
      * the first profiler will keep showing

    Scenario: Panelist clicks the back button while on the first profiler
      Given panelist opens the first profiler
      * panelist answers the first question
      * panelist proceeds to the next question
      When panelist clicks on the back button
      Then panelist will be redirected to the dashboard
      And no points will be rewarded

    @Smoke
    Scenario: Panelist completing the first profiler should be able to see surveys
      Given panelist answers all the questions of the first profiler
      When panelist closes the profiler end message
      Then panelist is redirected to the "dashboard" screen
      * panelist will see surveys
      * panelist will see the endless profiler
      * panelist will see the health banner

    @Smoke
    Scenario Outline: Panelist who completes the first profiler and sees surveys on the dashboard should be able to filter them
      Given panelist completes the first profiler
      * panelist is on the "dashboard" screen
      * panelist has all types of surveys on the dashboard
      When panelist selects the "<type>" filter
      Then "<type>" will be displayed

      Examples:
        | type            |
        | All surveys     |
        | Top Surveys     |
        | Ongoing Surveys |

    Scenario Outline: Panelist selects a filter that contains no surveys
      Given panelist is on the "dashboard" screen
      And panelist has no "<filter>"
      When panelist selects the "<filter>" filter
      Then panelist will see the message "No Surveys Yet, Select from any of the surveys here"

      Examples:
        | filter          |
        | Top Surveys     |
        | Ongoing Surveys |

    Scenario: When panelist clicks on the 'here' hyperlink, the all survey filter should be applied
      Given panelist selects a filter that returns no surveys
      When panelist clicks on the "here" hyperlink
      Then the filter is reset to "all surveys"
      And all available surveys will be displayed

    Scenario: When the dashboard is refreshed, the all surveys filter is applied
      Given panelist is on the "dashboard" screen
      And panelist selects a filter
      When panelist refreshes the page
      Then the filter is reset to "all surveys"
      And all available surveys will be displayed

    Scenario: The filter is reset to all surveys when we switch tabs
      Given panelist is on the "dashboard" screen
      * panelist selects a filter
      * panelist goes to another screen
      When panelist comes back to the "dashboard" tab
      Then the filter is reset to "all surveys"
      And all available surveys will be displayed

  Rule: Panelist with no surveys on the dashboard should see informative cards instead

    Background:
      Given panelist on the "dashboard" screen
      * panelist completes the first profiler
      * panelist has no surveys on the dashboard

    @Smoke
    Scenario: Panelists with psReason of 501 sees one card on the dashboard
      Given panelist has a psReason of 501
      When panelist signs in
      Then panelist will see the "You Have No Surveys Available" card

    @Smoke
    Scenario: Panelist with endless profiler and no surveys on the dashboard should see two cards
      Given the endless profiler is available
      When panelist goes to the dashboard tab
      Then card "Let's Get Warmed Up" will show
      And card "We're Finding You New Surveys" will show

    Scenario: Panelist with no endless profiler and no surveys on the dashboard should see one card
      Given the endless profiler is not available
      When panelist goes to the dashboard tab
      Then card "We're Finding You New Surveys" will show

    Scenario Outline: Selecting filters when no surveys are available
      Given card "We're Finding You New Surveys" is displayed on the dashboard
      When panelist selects the "<filter>" filter
      Then the card will keep showing

      Examples:
        | filter          |
        | All surveys     |
        | Top Surveys     |
        | Ongoing Surveys |