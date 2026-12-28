@NuCaptcha @ManualTesting
Feature: NuCaptcha
  As a panelist registering, signing in, forgetting password, or resetting password
  I should get a NuCaptcha by image or audio
  In order to verify that I'm not a robot

  @Smoke
  Scenario Outline: NuCaptcha is displayed on all 3 pages
    Given panelist on the <page> page
    And panelist enters valid credentials
    When panelist clicks on the <button> button
    Then panelist should be asked to fill the NuCaptcha

    Examples:
      | page            | button         |
      | sign in         | sign in        |
      | forgot password | reset password |
      | reset password  | submit         |

  @Smoke
  Scenario: NuCaptcha is displayed on the registration page
    Given panelist on the terms and conditions page
    And panelist checked all the checkboxes
    When panelist clicks on the signup button
    Then panelist should be asked to fill the NuCaptcha

  @Smoke
  Scenario Outline: Panelist using wrong NuCaptcha text code gets an error message
    Given NuCaptcha is displayed on the <page> page
    And panelist enters <characters> code for NuCaptcha
    When panelist clicks on the <button> button
    Then panelist will get an error message "Verification failed. Please try again."
    And NuCaptcha should generate new characters

    Examples:
      | page              | characters | button          |
      | Sign in           | empty      | Sign In         |
      | Sign in           | incorrect  | Sign In         |
      | Forgot Password   | empty      | Reset Password  |
      | Forgot Password   | incorrect  | Reset Password  |
      | Reset Password    | empty      | Change Password |
      | Reset Password    | incorrect  | Change Password |
      | Registration last | empty      | Sign Up         |
      | Registration last | incorrect  | Sign Up         |

  @Smoke
  Scenario Outline: Panelist uses the correct NuCaptcha text code will be redirected to the next page
    Given NuCaptcha is displayed on the <page> page
    And panelist enters the correct NuCaptcha code
    When panelist clicks on the <button> button
    Then panelist will <move_to_screen>

    Examples:
      | page              | button          | move_to_screen                                                                    |
      | Sign In           | Sign In         | be redirected to the dashboard page                                               |
      | Forgot Password   | Reset Password  | get an "All Set!" popup message                                                   |
      | Reset Password    | Change Password | get a "Password Changed" popup message and will be redirected to the sign in page |
      | Registration last | Sign Up         | get the "Almost There!" page                                                      |

  Scenario: Panelist clicks the NuCaptcha text challenge refresh button to generate a new code
    Given panelist on the sign in page
    And NuCaptcha text challenge is displayed
    When panelist clicks on the NuCaptcha refresh button
    Then a new NuCaptcha text code will be generated

  Scenario: Panelist uses an old NuCaptcha text code
    Given panelist on the sign in page
    And NuCaptcha text challenge is displayed
    And panelist clicks on the NuCaptcha refresh button
    When panelist enters the old NuCaptcha text challenge code
    And panelist clicks the sign in button
    Then panelist will get an error message "Verification failed. Please try again."

  Scenario: Panelist uses the newly generated NuCaptcha code
    Given panelist on the sign in page
    And NuCaptcha text challenge is displayed
    And panelist clicks on the NuCaptcha refresh button
    When panelist enters the newly generated NuCaptcha code
    And panelist clicks the sign in button
    Then panelist will be redirected to the dashboard screen

  Scenario Outline: Panelist uses the correct NuCaptcha audio code will be redirected to the next page
    Given NuCaptcha is displayed on the <page> page
    And panelist switches to the audio challenge
    And panelist enters the correct NuCaptcha audio code
    When panelist clicks on the <button> button
    Then panelist will <move_forward>

    Examples:
      | page              | button          | move_forward                                                                      |
      | Sign In           | Sign In         | be redirected to the dashboard page                                               |
      | Forgot Password   | Reset Password  | get an "All Set!" popup message                                                   |
      | Reset Password    | Change Password | get a "Password Changed" popup message and will be redirected to the sign in page |
      | Registration last | Sign Up         | get the "Almost There!" page                                                      |

  Scenario Outline: Panelist enters wrong NuCaptcha audio code gets an error message
    Given NuCaptcha is displayed on the <page> page
    And panelist switches to NuCaptcha audio challenge
    And panelist enters <characters> code for NuCaptcha
    When panelist clicks on the <button> button
    Then panelist will be redirected to NuCaptcha text challenge
    And panelist will get an error message "Verification failed. Please try again."

    Examples:
      | page              | characters | button          |
      | Sign in           | empty      | Sign In         |
      | Sign in           | incorrect  | Sign In         |
      | Forgot Password   | empty      | Reset Password  |
      | Forgot Password   | incorrect  | Reset Password  |
      | Reset Password    | empty      | Change Password |
      | Reset Password    | incorrect  | Change Password |
      | Registration last | empty      | Sign Up         |
      | Registration last | incorrect  | Sign Up         |

  Scenario: Panelist clicks the NuCaptcha audio challenge refresh button and generates a new audio code
    Given panelist is on the NuCaptcha audio challenge page
    And panelist played the audio challenge
    When panelist clicks the NuCaptcha refresh button
    And panelist plays the audio challenge
    Then panelist will hear a new code different from the old one

  Scenario: Panelist uses an old NuCaptcha audio code
    Given panelist on the sign in page
    And panelist switches to NuCaptcha audio challenge
    And panelist plays the audio challenge
    And panelist clicks the NuCaptcha refresh button
    And panelist enters the old audio challenge code
    When panelist clicks the sign in button
    Then panelist will be redirected to NuCaptcha text challenge
    And panelist will get an error message "Verification failed. Please try again."

  Scenario: Panelist uses the newly generated NuCaptcha audio code
    Given panelist on the sign in page
    And panelist switches to NuCaptcha audio challenge
    And panelist clicks on the NuCaptcha refresh button
    When panelist enters the newly generated NuCaptcha audio code
    And panelist clicks the sign in button
    Then panelist will be redirected to the dashboard screen

  Scenario: Panelist changes audio challenge speed
    Given panelist on the sign in page
    And panelist switches to the NuCaptcha audio challenge
    And panelist clicks on the three dots of the audio challenge
    And panelist increases the playback speed
    When panelist clicks on the audio challenge play button
    Then the audio challenge will playback faster

  Scenario Outline: Panelist using incorrect credentials doesn't get the NuCaptcha challenge
    Given panelist on the <page> page
    And panelist enters wrong <page> credentials
    When panelist clicks on the <button> button
    Then NuCaptcha will not be displayed

    Examples:
      | page            | button          |
      | Sign in         | Sign In         |
      | Forgot Password | Reset Password  |
      | Reset Password  | Change Password |
      | Registration    | Sign Up         |

  Scenario: Panelist modifies his login credentials with a nonexistent email after the NuCaptcha shows up
    Given panelist on the log in page
    * panelist enters valid credentials
    * panelist enters valid NuCaptcha code
    * panelist modifies email value to a non existent address
    When panelist clicks on the sign in button
    Then NuCaptcha should disappear
    And panelist should get error message "Invalid Password" and "The passwords you entered do not match. Please try again."

  Scenario: Panelist modifies his email to a nonexistent one in the forgot password screen after the NuCaptcha shows up
    Given panelist on the forgot password page
    * panelist enters existing email
    * panelist enters valid NuCaptcha code
    * panelist modifies email to a nonexistent email
    When panelist clicks on the reset password button
    Then NuCaptcha should disappear
    And panelist should get error message "We're sorry. We couldn't find that email in our records. Please try again."

  Scenario: Panelist modifies password values to in the reset password screen after the NuCaptcha shows up
    Given panelist on the reset password page
    * panelist enters identical valid passwords
    * panelist enters valid NuCaptcha code
    * panelist modifies passwords to non identical ones
    When panelist clicks on the reset password button
    Then NuCaptcha should disappear
    And panelist should get error message "Invalid Password" and "The passwords you entered do not match. Please try again."