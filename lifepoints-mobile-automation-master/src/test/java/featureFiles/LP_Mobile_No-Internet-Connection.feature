@NoInternet
Feature: Device not connected to the internet error message

  As a panelist, I should be notified when there is a problem with my connection in order to understand why the app is not responding

  @Smoke
  Scenario Outline: Panelist using the app with a lost connection should be notified with a message
    Given panelist not connected to the internet
    And panelist is using the app
    When panelist <action>
    Then panelist should <result> with "No internet connection" error displayed

    Examples:
      | action                                         | result                            |
      | clicks on another tab                          | be redirected to the selected tab |
      | clicks on a survey                             | see a white page open             |
      | clicks on a profiler                           | see a white page open             |
      | clicks on a section of the navigation drawer   | see the selected section open     |
      | clicks on the redeem button in the rewards tab | see a white screen open           |

  Scenario: When panelist opens the app with no internet connection, an error message will display
    Given panelist with no internet connection
    When panelist opens the app
    Then panelist should see a "No internet connection" error message

  Scenario: When panelist logs in with no internet connection, an error message will display
    Given panelist with no internet connection
    When panelist signs in
    Then panelist should see a "No internet connection" error message