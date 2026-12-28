@EditProfile
Feature: Edit profile's information
  As a panelist, I should be able to access and edit my profile's information in order to keep it up to date

  Scenario: panelist who is under my profile section should be able to edit the personal information
    Given panelist on the my profile section
    When panelist clicks on the edit icon of the personal information section
    Then panelist should be redirected to the "edit basic information" screen

  Scenario Outline: panelist on the "edit basic information" screen enters invalid information should not be able to save the updates
    Given panelist on my "edit basic information" screen
    And panelist enters "<value>" value in the "<field>" field
    When panelist clicks on the save button
    Then error "<error>" should be displayed under the "<field>" field

    Examples:
      | value                   | field          | error                                                                                                     |
      | empty                   | Address Line 1 | Address of primary residence is required                                                                  |
      | $                       | Address Line 1 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ººª'`. Let's try again. |
      | more than 80 characters | Address Line 1 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ººª'`. Let's try again. |
      | $                       | Address Line 2 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ººª'`. Let's try again. |
      | more than 80 characters | Address Line 2 | Your mailing address can only be up to 80 alphanumeric characters including .-,_#/ººª'`. Let's try again. |
      | empty                   | city           | City you live in is required                                                                              |
      | &                       | city           | Your city can only be up to 50 alphanumeric characters including '`.-()ª. Let's try again.                |
      | more than 50 characters | city           | Your city can only be up to 50 alphanumeric characters including '`.-()ª. Let's try again.                |
      | empty                   | postcode       | Postcode is required.                                                                                     |
      | invalid                 | postcode       | Show the correct postal code error message for each country                                               |

  @Smoke
  Scenario Outline: panelist on the "edit basic information" screen enters valid information should be able to save the new profile
    Given panelist on <panel> panel
    * panelist on the "edit basic information" screen
    * panelist updates the <field> field
    When panelist clicks on the save icon
    Then panelist should get a success popup message
    And the changed information is saved successfully

    Examples:
      | panel | field          |
      | any   | surname        |
      | any   | Address Line 1 |
      | any   | Address Line 2 |
      | any   | City           |
      | any   | Postcode       |
      | any   | sex            |
      | en-gb | gender         |
      | en-us | state          |

  Scenario: panelist edits information and clicks on the back arrow should not see any change in the information
    Given panelist on the "edit basic information" screen
    And panelist edits an information
    When panelist clicks on the back arrow button
    Then panelist will be redirected to the my profile screen
    And the profile shouldn't be updated