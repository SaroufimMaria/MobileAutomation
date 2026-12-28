@CustomErrors
Feature: Special handling of custom error types

  As an Admin,
  I should be able to stop a suspicious panelist,
  In order to limit his activity in the app

  @Smoke
  Scenario: Panelist with an http 406 error type should not be able to register
    When panelist completes registration with an http 406 classified email address
    Then the "We are sorry to inform you ... 30 days" error message will show

# panelists:
#      | platform | environment | panel | user                                             |
#      | android  | stable       | en-us | Panelist1_02.06.2023_AND-196_s@gmitesters.com    |
#      | android  | stable       | es-us | Panelist1_02.06.2023_AND-196_s_2@gmitesters.com  |
#      | android  | dev          | fr-fr | Panelist1_02.06.2023_AND-196@gmitesters.com      |
#      | android  | dev          | de-de | Panelist1_02.06.2023_AND-196_2@gmitesters.com    |
#      | iOS      | stable       | en-us | Panelist1_02.08.2023_IOS3-181_s@gmitesters.com   |
#      | iOS      | stable       | es-us | Panelist1_02.08.2023_IOS3-181_s_2@gmitesters.com |
#      | iOS      | dev          | fr-fr | Panelist1_02.08.2023_IOS3-181@gmitesters.com     |
#      | iOS      | dev          | de-de | Panelist1_02.08.2023_IOS3-181_2@gmitesters.com   |

  Scenario: Unsubscribed suspicious panelists should be classified as http 409 users
    Given panelist PsReason is set to 501
    When panelist unsubscribes
    Then panelist is classified as an http 409 user

  @Smoke
  Scenario: Panelist with an http 409 error type should not be able to register
    When panelist completes registration with an http 409 classified email address
    Then the "We are sorry to inform you ... 30 days" error message will show

  Scenario: Close the popup
    Given panelist sees the  "We are sorry to inform you ... 30 days" popup
    When panelist clicks on the "ok" button
    Then the popup will dismiss