@Registration
Feature: Mobile Native Registration
  As a panelist, I should be able to register myself from the app in order to log in and start using it.

  Scenario: panelist can access the registration page from the sign up screen
    Given panelist is on the sign up screen
    And panelist enters a valid email address format
    When panelist clicks on the sign-up button
    Then panelist should be redirected to the registration page

  Scenario: panelist can access the registration page from the sign in screen
    Given panelist is on the sign in page
    When panelist clicks on the sign-up button
    Then panelist should be redirected to the registration page

  @Smoke @Fail @RegScreen1
  Scenario Outline: panelist on the "let's get started" screen enters invalid information should get error messages
    Given panelist is on the "let's get started" screen
    And panelist enters "<value>" value in the "<field>" field
    When panelist clicks on the next button
    Then error "<error>" should be displayed under the "<field>" field

    Examples:
      | value                   | field         | error                                                                                                            |
      | empty                   | First Name    | First name is required.                                                                                          |
      | $                       | First Name    | Sorry. First name can have only alphabetic characters and the following special characters .-_. Let's try again. |
      | Tes tt                  | First Name    | Sorry. First name can have only alphabetic characters and the following special characters .-_. Let's try again. |
      | empty                   | Last Name     | Last name is required.                                                                                           |
      | $                       | Last Name     | Sorry. Last name can have only alphabetic characters and the following special characters .-_. Let's try again.  |
      | Tes tt                  | Last Name     | Sorry. Last name can have only alphabetic characters and the following special characters .-_. Let's try again.  |
      | empty                   | Email Address | Email address is required.                                                                                       |
      | qer                     | Email Address | Please enter a valid email address. For example john_doe@email.com                                               |
      | test@gmail.commmmm      | Email Address | Please enter a valid email address. For example john_doe@email.com                                               |
      | More than 50 characters | Email Address | Your email address is too long. Please enter a valid email address with maximum 50 characters.                   |

  Scenario Outline: panelist on the "let's get started" screen enters invalid information in the confirm email address field should get error messages
    Given panelist is on the "let's get started" screen
    And panelist enters "<email-value>" value in the "Email Address" field
    And panelist enters "<confirm-email-value>" value in the "Confirm Email Address" field
    When panelist clicks on the next button
    Then error "<error>" should be displayed under the "Confirm Email Address" field

    Examples:
      | email-value    | confirm-email-value | error                         |
      | empty          | empty               | no error should show          |
      | qer            | empty               | Emails must match. Try again. |
      | test@gmail.com | test@test.com       | Emails must match. Try again. |

  Scenario: panelist on the "let's get started" screen enters valid special characters in the first and last name fields should be accepted
    Given panelist is on the "let's get started" screen
    * panelist enters "T.e-s_t" value in the "First Name" field
    * panelist enters "T.e-s_t" value in the "Last Name" field
    * panelist enters valid email and confirm email values
    When panelist clicks on the next button
    Then the "Create Password" screen will show

  @RegScreen1
  Scenario: panelist on the "let's get started" screen enters valid information will be redirected to the create password screen
    Given panelist is on the "let's get started" screen
    * panelist enters a valid first name
    * panelist enters a valid last name
    * panelist enters a valid email address
    * panelist enters a valid confirm email address
    When panelist clicks on the next button
    Then panelist will be redirected to the "Create A Password" screen

  @Smoke @Fail @RegScreen2
  Scenario Outline: panelist enters incorrect password format will get error messages
    Given panelist is on the "Create A Password" screen
    * panelist enters "<password>" in the Password field
    * panelist enters "<confirm_password>" in the Confirm Password field
    When panelist clicks on the next button
    Then panelist will get "<pass_msg>" error message under the Password field
    And panelist will get "<conf_pass_msg>" error message under the Confirm Password field

    Examples:
      | password                                            | confirm_password | pass_msg                                       | conf_pass_msg                   |
      | empty                                               | empty            | Password is required. Please enter a password. |                                 |
      | a                                                   | empty            | The password is too short! Please try again.   | Passwords must match. Try again |
      | more than 20 characters                             | empty            | The password is too long! Please try again.    | Passwords must match. Try again |
      | testtest                                            | Test123!         | Invalid Password                               | Passwords must match. Try again |
      | TESTTEST                                            | Test123!         | Invalid Password                               | Passwords must match. Try again |
      | 1287301                                             | Test123!         | Invalid Password                               | Passwords must match. Try again |
      | containing one of the symbols .,/<>";:][{}+=_-()?`~ | Test123!         | Invalid Password                               | Passwords must match. Try again |
      | Test 123!                                           | Test 123!        | Invalid Password                               |                                 |

  @RegScreen2
  Scenario: panelist enters correct password format should be able to continue to the start your profile screen
    Given panelist is on the "Create A Password" screen
    * panelist enters a valid password format
    * panelist re-enters the same password to confirm it
    When panelist clicks on the next button
    Then panelist should be taken to the start your profile screen

  Scenario Outline: panelist clicks on the show password icon should be able to see the password
    Given panelist on the "Create A Password" screen
    When panelist clicks on the show password icon of the "<field>" field
    Then panelist should be able to see the entered characters
    Examples:
      | field            |
      | Password         |
      | Confirm Password |

  @Smoke @Fail @RegScreen3
  Scenario Outline: panelist on the "Start Your Profile" screen enters information in the wrong format should get error messages
    Given panelist on the "Start Your Profile" screen
    And panelist <action> the <parameter> parameter
    When panelist clicks on the next button
    Then panelist should get the "<error>" error messages

    Examples:
      | action             | parameter     | error                                                                                                                      |
      | doesn't select     | sex           | Please select your gender.                                                                                                 |
      | enters "38/1/2000" | date of birth | Please select a valid date of birth                                                                                        |
      | enters "29/2/2001" | date of birth | Please select a valid date of birth                                                                                        |
      | enters "31/4/2000" | date of birth | Please select a valid date of birth                                                                                        |
      | enters "1/1/1922"  | date of birth | Please select a valid date of birth                                                                                        |
      | enters "1/1/2020"  | date of birth | Sorry. You are not old enough to become a member of LifePoints but we would love to hear from you when you're 16 or older. |

  @Fail @RegScreen3uk
  Scenario: en-gb panelist who does not select the gender should not be able to access the address registration screen
    Given an en-gb panelist on the "Start Your Profile" screen
    And panelist does not select a gender
    And panelist enters the right date format
    And panelist enters a valid date format
    When Panelist clicks on the next button
    Then panelist should see the error message "Please select your gender identity"

  @RegScreen3uk
  Scenario: en-gb panelist who selects a gender and has entered the right date format and selected a sex should be able to access the address registration screen
    Given an en-gb panelist on the "Start Your Profile" screen
    * panelist selects a gender
    * panelist enters the right date format
    * panelist enters a valid date format
    When Panelist clicks on the next button
    Then panelist should be redirected to the address registration screen

  @RegScreen3
  Scenario: panelist enters valid information format should be able to access the address registration screen
    Given panelist on the "Start Your Profile" screen
    * panelist selects the sex
    * panelist enters a valid date of birth
    When panelist clicks on the next button
    Then panelist should be taken to the address registration screen

  Scenario: panelist who clicks on the sex tooltip should see a message
    Given panelist on the "Start Your Profile" screen
    When panelist clicks on the tooltip of the sex field
    Then panelist should see the popup message "This is so we can send you surveys that are right for you."

  Scenario: en-gb panelist who clicks on the gender tooltip should see a message
    Given an en-gb panelist on the "Start Your Profile" screen
    When panelist clicks on the tooltip of the gender field
    Then panelist should see the popup message "Creating an inclusive and diverse community is fundamental to LifePoints. We'd like to make sure you can join as your authentic self - so tell us how you identify."

  @Smoke @Fail @RegScreen4
  Scenario Outline: panelist on the Address screen enters invalid information format should not be able to access to the terms & conditions screen
    Given panelist on the "Address" screen
    And panelist enters "<data>" as the <parameter>
    When panelist clicks on the next button
    Then panelist should get "<error>" error messages

    Examples:
      | data                    | parameter      | error                                                                                                      |
      | empty                   | address line 1 | Address of primary residence is required.                                                                  |
      | &                       | address line 1 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ºª'`(). Let's try again. |
      | more than 80 characters | address line 1 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ºª'`(). Let's try again. |
      | &                       | address line 2 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ºª'`(). Let's try again. |
      | more than 80 characters | address line 2 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ºª'`(). Let's try again. |
      | empty                   | city           | City you live in is required.                                                                              |
      | &                       | city           | Your city name can only be up to 50 alphanumeric characters including '`.-()ª. Let's try again.            |
      | more than 50 characters | city           | Your city name can only be up to 50 alphanumeric characters including '`.-()ª. Let's try again.            |
      | empty                   | postcode       | Postcode is required.                                                                                      |
      | invalid format          | postcode       | Show the correct postal code error message for each country.                                               |

  @RegScreen4
  Scenario Outline: panelist on the "Address" screen enters valid special characters in different fields should proceed to the "Terms & Conditions" screen
    Given panelist on the "Address" screen
    And panelist enters "<data>" value in the "<parameter>" field
    And panelist enters valid values in all other fields
    When panelist clicks on the next button
    Then panelist will be redirected to the "Terms & Conditions" screen

    Examples:
      | data                   | parameter      |
      | Test Test .-,_#/ºª'`() | Address line 1 |
      | empty                  | Address line 2 |
      | Test Test .-,_#/ºª'`() | Address line 2 |
      | Test Test '`.-()ª      | City           |

  @RegScreen4
  Scenario: panelist on the registration address screen who enters valid information format should be able to access the terms & conditions screen
    Given panelist on the "Address" screen
    * panelist enters a valid address line 1 format
    * panelist enters a valid address line 2 format
    * panelist enters a valid city format
    * panelist enters a valid postcode format
    When panelist clicks on the next button
    Then panelist will be redirected to the "Terms & Conditions" screen

  @RegScreen5
  Scenario: panelist who does not accept all the terms and conditions should not be able to click on the Sign up button
    Given panelist is on the "Terms & Conditions" screen
    When panelist checks only two of the terms and conditions
    Then the sign-up button will remain disabled

  @RegScreen5
  Scenario Outline: panelist should be able to open and read the terms and conditions policies
    Given panelist is on the "Terms and Conditions" screen
    When panelist clicks on the "<hyperlink>" hyperlink
    Then panelist should be redirected to the <page> page

    Examples:
      | hyperlink                     | page                                       |
      | Panel Privacy Policy          | Lifepoints panel privacy and policy        |
      | Membership Terms & Conditions | Lifepoints membership terms and conditions |
      | Rewards Program Terms         | Lifepoints rewards program terms           |

  @Smoke @RegScreen5
  Scenario: panelist who checks all the terms and conditions should be able to create the account
    Given panelist is on the "Terms and Conditions" screen
    And panelist checks the four terms and conditions
    When panelist clicks on the sign up button
    Then panelist will get the "Almost there!" popup

  @ResendEmail
  Scenario: panelist should be able to ask to get another verification link
    Given panelist has completed registration
    And panelist is on the "Almost there!" page
    When panelist clicks on the resend email button
    Then panelist should be redirected to the resend email screen

  @Fail @ResendEmail
  Scenario Outline: panelist enters invalid email address format on the resend email screen should get an error message
    Given panelist is on the resend email screen
    And panelist enters "<email>" email address
    When panelist clicks on the submit button
    Then panelist should get the <error_message> error message

    Examples:
      | email                   | error_message                                                                                  |
      | empty                   | Please enter a valid email address. For example john_doe@email.com.                            |
      | afvfsv                  | Please enter a valid email address. For example john_doe@email.com.                            |
      | test@test.coommmmm      | We're Sorry. We couldn't find that email in our records. Please try again                      |
      | More than 50 characters | Your email address is too long. Please enter a valid email address with maximum 50 characters. |

  @Success @ResendEmail
  Scenario: panelist enters a valid email address in the resend email screen should receive another verification link
    Given panelist is on the resend email screen
    And panelist enters a valid email address
    When panelist clicks on the submit button
    Then panelist should see the "All Set!" popup message
    And panelist should receive a new email verification link

  Scenario: panelist should be able to check previous screens when in the registration process
    Given panelist is on any screen of the registration process
    When panelist clicks on the back button
    Then panelist should see the previous screen

  Scenario: panelist should be able to go directly to the sign-in page using the sign-in button when in the registration process
    Given panelist is on any screen of the registration process
    When panelist clicks on the sign in button
    Then panelist should be redirected to the sign in screen

  @Smoke @Deeplink
  Scenario: Panelist registers and verifies his account
    Given panelist registers through the app
    And panelist receives the registration verification email
    When panelist clicks on the verify account deeplink in the email
    Then the LifePoints app will launch
    And panelist is automatically logged in
    And panelist sees the first profiler popping up
