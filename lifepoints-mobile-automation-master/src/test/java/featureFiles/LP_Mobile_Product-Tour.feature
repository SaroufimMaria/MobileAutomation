@ProductTour
Feature: Product Tour
  As a panelist that just registered, I should receive a tour in order to guide me through my first steps in this journey.

#  The tours screens can be seen here: https://www.figma.com/file/5eB57h7y5P4m4Dv93niJxw/LifePoints?node-id=35%3A8022

# Tour 0: First profiler tour; a 9 screens tour showing the "Complete your first profile. It's quick and easy." as the last screen
# Tour 1: 10 screens tour with screen 4 pointing to the banners and showing "Your first survey is waiting" as the last screen
# Tour 2: One screen tour "Your first survey is waiting"
# Tour 3: Tour 1 but showing "We'll notify you when your customised dashboard is ready" as the last screen
# Tour 4: Tour 1 without the 4th screen showing a total of 9 screens
# Tour 5: Tour 1 without the 4th screen showing a total of 9 screens with last screen "We'll notify you when your customised dashboard is ready"

  Rule: The first profiler tour will show only if the panelist hasn't taken the first profiler banner

    Background:
      Given a newly registered panelist

    @Smoke
    Scenario: Panelist who logs in for the first time should see tour 0
      When panelist logs in for the first time
      Then tour 0 will show up
      And panelist can navigate through all the tour's screens

    Scenario: Panelist who uninstalls and installs the app again without taking the first profiler should see tour 0
      Given panelist logs in
      * panelist does not take the first profiler
      * panelist uninstalls the app
      * panelist installs the app
      When panelist logs in for the first time to the newly installed app
      Then panelist should see tour 0
      And panelist can navigate through all the tour's screens

  Rule: Panelist with a completed first profiler, uninstalls then installs the app, will see up to 5 different tours under specific conditions

    Background:
      Given a panelist that has taken the first profiler
      And panelist uninstalled the app
      And panelist installed the app again

    @Smoke
    Scenario: Panelist who has surveys and banners on the dashboard will see tour 1
      When panelist logs in for the first time
      And panelist sees surveys on the dashboard
      And panelist sees banners on the dashboard
      Then tour 1 will show up
      And panelist can navigate through all the tour's screens

    @Smoke
    Scenario: Panelist who has banners but no surveys on the dashboard will see tour 3
      When panelist logs in for the first time
      And panelist sees no surveys on the dashboard
      And panelist sees banners on the dashboard
      Then tour 3 will show up
      And panelist can navigate through all the tour's screens

    @Smoke
    Scenario: Panelist who has surveys but no banners on the dashboard will see tour 4
      When panelist logs in for the first time
      And panelist sees surveys on the dashboard
      And panelist sees no banners on the dashboard
      Then tour 4 will show up
      And panelist can navigate through all the tour's screens

    @Smoke
    Scenario: Panelist who has no surveys and no banners on the dashboard will see tour 5
      When panelist logs in for the first time
      And panelist sees no surveys on the dashboard
      And panelist sees no banners on the dashboard
      Then tour 5 will show up
      And panelist can navigate through all the tour's screens

    @Smoke
    Scenario: Panelist finishes tour 1 and kills the app, sees tour 2 when the app is relaunched
      Given panelist completes tour 1
      And panelist kills the app
      When panelist relaunches the app
      Then panelist will see tour 2
      And panelist can close the tour

    Scenario: Panelist skips tour 2 and kills the app, will see the tour again on relaunch
      Given panelist sees tour 2
      And panelist skips tour 2
      And panelist kills the app
      When panelist relaunches the app
      Then panelist will see tour 2

    Scenario: Panelist finishes tour 4 and kills the app, sees tour 2 when the app is relaunched
      Given panelist completes tour 4
      And panelist kills the app
      When panelist relaunches the app
      Then panelist will see tour 2

    Scenario: Panelist skips tour 1 from any screen and kills the app, will see tour 2 now
      Given panelist sees the first few screens of tour 1
      And panelist skips tour 1 from any screen
      And panelist kills the app
      When panelist relaunches the app
      Then panelist will see tour 2

    Scenario: Panelist skips tour 4 from any screen and kills the app, will see tour 2 now
      Given panelist sees the first few screens of tour 4
      And panelist skips tour 4 from any screen
      And panelist kills the app
      When panelist relaunches the app
      Then panelist will see tour 2

    Scenario Outline: When the social media icon is clicked, panelist should be redirected to the LifePoints' social media page
      Given panelist sees a tour and reaches the "Help others earn on the go" screen
      When panelist clicks the <social> logo
      Then panelist is redirected to the LifePoints <social> page

      Examples:
        | social    |
        | facebook  |
        | twitter   |
        | instagram |

  Rule: When the "Don't show again" is checked in a tour, the tour shouldn't show again

    Scenario: When panelist selects the don't show again checkbox in tour 2, it shouldn't show again
      Given panelist sees tour 2
      And selects the don't show again checkbox
      And skips the tour
      And panelist kills the app
      When panelist relaunches the app
      Then tour 2 will not show anymore

  Rule: When a tour is skipped, it shouldn't show again

    Scenario Outline: Panelist skips a tour from any screen and kills the app, it shouldn't show again
      Given panelist sees the first few screens of <tour>
      And panelist skips <tour> from any screen
      And panelist kills the app
      When panelist relaunches the app
      Then <tour> will not show anymore

      Examples:
        | tour   |
        | tour 0 |
        | tour 1 |
        | tour 3 |
        | tour 4 |
        | tour 5 |

  Rule: When a tour is fully seen, and we refresh the dashboard, the tour shouldn't show again

    Scenario Outline: When a tour is fully seen, it shouldn't show again
      Given panelist finishes <tour>
      And panelist refreshes the dashboard
      Then <tour> will not show again

      Examples:
        | tour   |
        | tour 0 |
        | tour 1 |
        | tour 3 |
        | tour 4 |
        | tour 5 |

  Rule: When the app is killed during a tour, it shouldn't show again

    Scenario Outline: When panelist kills the app during a tour, it shouldn't show again
      Given panelist sees <tour>
      And panelist kills the app before reaching its last screen
      When panelist relaunches the app
      Then <tour> will not show again

      Examples:
        | tour   |
        | tour 0 |
        | tour 1 |
        | tour 3 |
        | tour 4 |
        | tour 5 |

  Rule: When panelist completes a survey, no tour should show

    @Smoke
    Scenario: Panelist completes a survey without checking the "Don't show again" checkbox of tour 2, the tour shouldn't show again
      Given tour 2 have the "Don't show again" unchecked
      And panelist completes a survey
      When panelist kills and relaunches the app
      Then tour 2 will not show again

    Scenario: Panelist completes a survey with tour 2 skipped, the tour shouldn't show again
      Given panelist skipped tour 2
      And panelist completes a survey
      When panelist kills and relaunches the app
      Then tour 2 will not show again