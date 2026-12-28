@VerityCheck
Feature: EN-US Account Verity Check
  As a en-us panelist, I will be prompted with account check questions upon email verification in order to validate the
  integrity of my registered account

# Correct answers for the verity check questions

#  | Country | Parks                                            | Hospital             | Driver's License |
#  | Lucas   | Whitehouse Village Park; Stitt Park; Otsego Park | Wood County Hospital | Not listed       |

# Set the AddressQC=ON instead of OFF in the override URL:
# https://www.lifepointspanel.com/en/tester-locale-override?locale=en-gb&override=on&QC=OFF&FIPQC=OFF&IPQC=OFF&EmailQC=OFF&AddressQC=ON&NuDetect=OFF&checksum=6c0f74ad250158524390cf71a38eb98a&ip=2.16.126.55

  @Smoke
  Scenario: Newly registered en-US panelist will receive the verity questions upon email verification
    Given a panelist registers on the en-us panel with the following info
      | First Name | Last Name | Mailing/Street Address | State | City         | Zip code |
      | Cassie     | Punches   | 17028 Pratt Ln         | Ohio  | Grand Rapids | 43522    |
    When panelist clicks the DOI link to verify his email
    Then panelist gets three questions to answer before his email is verified

  Scenario: Panelist answering 3 correct questions will successfully get his email verified
    Given panelist on the verity check page
    When panelist answers all three questions correctly
    Then panelist's email will be successfully verified
    And panelist will be redirected to the dashboard screen

  @Smoke
  Scenario: Panelist answering 2 correct questions will successfully get his email verified
    Given panelist on the verity check page
    When panelist answers two out of three correct questions
    Then panelist's email will be successfully verified
    And panelist will be redirected to the dashboard screen

  @Smoke
  Scenario: Panelist answering 1 correct question will fail email verification
    Given panelist on the verity check page
    When panelist answers one out of three correct question
    Then panelist will be redirected to LifePoint web home page
    And panelist will get an error message that he hasn't been qualified

  Scenario: Panelist answering all questions wrong will fail email verification
    Given panelist on the verity check page
    When panelist answers all three questions wrong
    Then panelist will be redirected to LifePoint web home page
    And panelist will get an error message that he hasn't been qualified
