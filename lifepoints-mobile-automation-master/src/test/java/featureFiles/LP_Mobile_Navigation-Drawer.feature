@NavigationDrawer
Feature: Navigation Drawer

  As a panelist, I should have a navigation drawer on the left to be able to change and see important information of my account

  Scenario Outline: Panelist should be able to open the navigation drawer
    Given panelist is on the "<screen>" screen
    When panelist clicks on the profile icon
    Then the navigation drawer will open

    Examples:
      | screen    |
      | dashboard |
      | rewards   |
      | community |
      | help      |

  @Smoke
  Scenario Outline: Panelist who has the navigation drawer opened should be able to access all its sections
    Given panelist opens the navigation drawer
    When panelist clicks on the "<section>"
    Then panelist will be redirected to the "<screen>" screen

    Examples:
      | section                            | screen                        |
      | My Profile link                    | My profile                    |
      | Data Usage & Preferences link      | Data Usage & Preferences      |
      | Membership Terms & Conditions link | Membership Terms & Conditions |
      | Panel Privacy Policy link          | Panel Privacy Policy          |
      | Rewards Program Terms link         | Rewards Program Terms         |
      | Sign Out button                    | Sign-in                       |
      | Facebook icon                      | LifePoints Facebook web view  |
      | Twitter icon                       | LifePoints Twitter web view   |
      | Instagram icon                     | LifePoints Instagram web view |

  Scenario: Panelist who accesses the Data Usage & Preferences screen should be able to modify the parameters
    Given panelist opens the Data Usage & Preferences section
    And panelist toggles a switch
    When panelist clicks the save changes button
    Then the switch will change state

  @Smoke
  Scenario: Panelist that clicks on the sign out button should be signed out from the account
    Given panelist opens the navigation drawer
    When panelist clicks on the sign out button
    Then panelist will be redirected to the "sign in" screen

  Scenario: Panelist who signs out from the account should be able to sign in again
    Given panelist opens the navigation drawer
    * panelist clicks on the sign out button
    * panelist enters the valid credentials
    When panelist clicks on the "sign in" button
    Then panelist will be redirected to the "dashboard" screen

  Scenario Outline: Panelist who clicks the "back to top" button on web pages should go to the top of the page
    Given panelist on the "<page>" page
    When panelist clicks on the "back to top" button
    Then the page will scroll to the top

    Examples:
      | page                               |
      | Data Usage & Preferences link      |
      | Membership Terms & Conditions link |
      | Panel Privacy Policy link          |
      | Rewards Program Terms link         |

  Scenario: Panelist closes the navigation drawer
    When panelist closes the navigation drawer
    Then the drawer will dismiss
