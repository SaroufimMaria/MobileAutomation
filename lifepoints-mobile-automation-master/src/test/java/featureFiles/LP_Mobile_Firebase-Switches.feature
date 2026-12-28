@FirebaseSwitches
Feature: Firebase Switches

  As an admin, I should be able to enable or disable features from firebase, in order to show or hide them from the app

  @Smoke
  Scenario: Panelist sees the product tour only if the product tour switch is enabled from Firebase
    Given the product tour switch is enabled on Firebase
    When panelist signs in
    Then panelist should see the product tour

  Scenario: Panelist should not see the product tour if the product tour switch is disabled on Firebase
    Given the product tour switch is disabled on Firebase
    When panelist signs in
    Then panelist should not see the product tour

  @Smoke
  Scenario: Panelist sees the maintenance page only if the maintenance page switch is enabled on Firebase
    Given panelist is using the app
    When the maintenance page switch is enabled on Firebase
    Then panelist should see the maintenance page popping up

  Scenario: Panelist should be able to use the app normally if the maintenance page switch is disabled on Firebase
    Given the maintenance page switch is disabled on Firebase
    When panelist launches the app
    Then panelist will be redirected to the dashboard screen

  @Smoke
  Scenario: Panelist should be forced to update the app if the app's version is lower than that set in Firebase
    Given the force update version is set on Firebase
    And panelist app version is lower than that of Firebase
    When panelist opens the app
    Then panelist should see the force update popup window

  Scenario Outline: Panelist should not be forced to update the app if the app's version is equal or higher than that set in Firebase
    Given the force update version is set on Firebase
    And panelist app version is <version> that of Firebase
    When panelist opens the app
    Then panelist will be redirected to the dashboard

    Examples:
      | version     |
      | equal to    |
      | higher than |

  @Smoke
  Scenario Outline: Panelist sees the profiler banners only if the Firebase switches are enabled
    Given the <banner> banner switch is enabled on Firebase
    When panelist signs in
    Then the <banner> banner will show on the dashboard

    Examples:
      | banner  |
      | health  |
      | endless |

  Scenario Outline: Panelist should not see the profiler banners if the Firebase switches are disabled
    Given the <banner> banner switch is disabled on Firebase
    When panelist signs in
    Then the <banner> banner will not show on the dashboard

    Examples:
      | banner  |
      | health  |
      | endless |

  @Smoke
  Scenario: Panelist sees the rate review prompt only if the Firebase switch is enabled
    Given the rate review prompt switch is enabled on Firebase
    When panelist finishes a survey
    Then the rate review prompt will show

  Scenario: Panelist should not see the rate review prompt if the Firebase switch is disabled
    Given the rate review prompt switch is disabled on Firebase
    When panelist finishes a survey
    Then the rate review prompt will not show
    And panelist should be redirected to the dashboard

  @Smoke
  Scenario Outline: Panelist sees the NuCaptcha only if the Firebase switch is enabled
    Given the <screen> NuCaptcha switch is enabled on Firebase
    And panelist inputs the correct data
    When panelist proceeds to the next page
    Then the <page> NuCaptcha will show

    Examples:
      | screen          |
      | login           |
      | forgot password |
      | reset password  |

  Scenario Outline: Panelist should not see the NuCaptcha if the Firebase switch is disabled
    Given the <screen> NuCaptcha switch is disabled on Firebase
    And panelist inputs the correct data
    When panelist hits the button to proceed
    Then the <page> NuCaptcha will not show
    And panelist will be redirected to the next screen

    Examples:
      | screen          |
      | login           |
      | forgot password |
      | reset password  |

  @Smoke @iOS
  Scenario: Admin can clear the cache on iOS from firebase switch
    Given the admin sets the date of today on Firebase caching switch
    When panelist signs in
    Then the configuration files' data in the app will be refreshed