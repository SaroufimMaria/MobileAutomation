@Qubed
Feature: Qubed Panelists

  As an Admin,
  I should be able to qube a panelist with a suspicious activity,
  In order to limit his activity in the app

  Rule: Panelist with a PsReason of 719 or 720 should not be able to login or take surveys

    @Smoke
    Scenario Outline: Panelist who is Qubed with 719 or 720 psReason should not be able to login
      Given panelist on the sign in screen
      * panelist enters valid credentials
      * panelist is Qubed with psReason <psReason>
      When panelist clicks on the sign in button
      Then panelist should get the membership cancelled popup error message
      Examples:
        | psReason |
        | 719      |
        | 720      |

    Scenario: Panelist who gets the membership cancelled popup error message should be able to close the window
      Given panelist gets the membership cancelled popup error message
      When panelist clicks on the ok button
      Then the popup window should dismiss

    @Smoke
    Scenario: Panelist who gets the membership cancelled popup error and clicks on the contact us button should be redirected to the help center
      Given panelist gets the membership cancelled popup error message
      When panelist clicks on the contact us button
      Then panelist should be redirected to the help center screen

    @Smoke
    Scenario Outline: panelist whose psReason is set to 719 or 720 while using the app should not be able to take surveys and should get logged out
      Given panelist is on the dashboard screen
      And panelist is set as suspicious with psReason <PsReason>
      When panelist clicks on a survey
      Then panelist should be logged out automatically
      And panelist should get the membership cancelled popup error message

      Examples:
        | PsReason |
        | 719      |
        | 720      |

    @Smoke
    Scenario Outline: panelist who is set as suspicious 719 while using the app should still be able to complete the profilers
      Given panelist is on the dashboard screen
      And panelist is set as suspicious with psReason 719
      When panelist clicks on the <banner> profiler
      Then panelist should be able to complete the profiler

      Examples:
        | banner  |
        | first   |
        | endless |
        | health  |

    @Smoke
    Scenario Outline: panelist who is set as suspicious 720 while using the app should still be able to complete the profilers
      Given panelist is on the dashboard screen
      And panelist is set as suspicious with psReason 720
      When panelist clicks on the <banner> profiler
      Then panelist should be able to complete the profiler

      Examples:
        | banner  |
        | first   |
        | endless |
        | health  |

  Rule: Panelist with a PsReason of 801 should not be able to redeem rewards

    @Smoke
    Scenario Outline: Panelist who is Qubed with psReason 801 should not be able to redeem rewards
      Given panelist on the <tab> tab
      And panelist has enough points to redeem
      And panelist is Qubed with psReason 801
      When panelist clicks on the <button> button
      Then panelist should get the redemption unavailable popup window

      Examples:
        | tab       | button             |
        | dashboard | Redeem             |
        | rewards   | Redeem             |
        | rewards   | Brows your rewards |

    Scenario: Panelist who gets the redemption unavailable popup and clicks on the ok button should dismiss the popup
      Given panelist gets the redemption unavailable popup
      When panelist clicks on the ok button
      Then the popup should dismiss

    Scenario: Panelist who gets the redemption unavailable popup and clicks on the get help button should be redirected to the help center
      Given panelist gets the redemption unavailable popup
      When panelist clicks on the get help button
      Then panelist should be redirected to the help center

    Scenario Outline: Panelist who gets the redemption unavailable popup and clicks on the account link should be redirected to the my account screen
      Given panelist on the <tab> tab
      And panelist seeing the redemption unavailable popup window
      When panelist clicks on the account link
      Then panelist should be redirected to the my account screen

      Examples:
        | tab       |
        | dashboard |
        | rewards   |
        | rewards   |