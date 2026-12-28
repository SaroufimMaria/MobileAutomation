@Permissions
Feature: Camera and Audio Access Permissions
  As a panelist, I should be asked for permission to allow camera, audio, and notifications, in order to take surveys that require these permissions

  @Smoke
  Scenario: Panelist launches the app for the first time, sees the camera permission popup
    When panelist launches the app for the first time
    Then the camera permission popup will show

  @iOS
  Scenario Outline: Panelist answers the camera permission popup
    Given the camera permission popup is shown
    When panelist clicks "<button>"
    Then the app will "<access>" access to the camera of the device
    And the camera permission popup will dismiss

    Examples:
      | button                      | access   |
      | on the "Ok" button          | have     |
      | on the "Don't Allow" button | not have |

  @Android
  Scenario Outline: Panelist answers the camera permission popup
    Given the camera permission popup is shown
    When panelist clicks "<button>"
    Then the app will "<access>" access to the camera of the device
    And the camera permission popup will dismiss

    Examples:
      | button                              | access   |
      | on the "While using the app" button | have     |
      | on the "Only this time" button      | have     |
      | on the "Don't allow" button         | not have |
      | outside the popup                   | not have |

  @Smoke
  Scenario: When the camera permission popup is dismissed, the audio permission popup will show
    When the camera permission popup is dismissed
    Then the audio permission popup will show

  @iOS
  Scenario Outline: Panelist answers the audio permission popup
    Given the audio permission popup is shown
    When panelist clicks "<button>"
    Then the app will "<access>" access to the audio of the device
    And the audio permission popup will dismiss

    Examples:
      | button                      | access   |
      | on the "Ok" button          | have     |
      | on the "Don't Allow" button | not have |

  @Android
  Scenario Outline: Panelist answers the audio permission popup
    Given the audio permission popup is shown
    When panelist clicks "<button>"
    Then the app will "<access>" access to the audio of the device
    And the audio permission popup will dismiss

    Examples:
      | button                              | access   |
      | on the "While using the app" button | have     |
      | on the "Only this time" button      | have     |
      | on the "Don't allow" button         | not have |
      | outside the popup                   | not have |

  @iOS @Smoke
  Scenario: When the audio permission popup is dismissed, the notifications permission popup will show
    When the audio permission popup is dismissed
    Then the notifications permission popup will show

  @iOS
  Scenario Outline: Panelist answers the notifications permission popup
    Given the camera permission popup is shown
    When panelist clicks "<button>"
    Then the app will "<access>" to receive notifications
    And the notifications permission popup will dismiss

    Examples:
      | button                      | access      |
      | on the "Allow" button       | be able     |
      | on the "Don't Allow" button | not be able |

  Scenario Outline: Panelist opens a camera/audio survey after accepting the permissions on launch
    Given panelist accepts the "<permission>" permission popup on first launch
    When panelist opens a survey that requires the "<permission>"
    Then panelist will be able to take the survey

    Examples:
      | permission |
      | camera     |
      | audio      |

  @Android
  Scenario: Panelist denying permissions on first launch
    Given panelist denies the permissions on first launch
    And panelist opens a survey which needs camera/audio permissions
    And the audio/camera permissions pop up
    When panelist denies the permissions
    Then a popup will show asking the panelist to give permissions from the phone's settings

  @iOS
  Scenario: Panelist denying permissions on first launch
    Given panelist denies the permissions on first launch
    When panelist opens a survey which needs camera/audio permissions
    Then a popup will show asking the panelist to give permissions from the phone's settings