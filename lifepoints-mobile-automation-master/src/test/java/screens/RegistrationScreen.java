package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import jdk.jshell.spi.ExecutionControlProvider;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import runners.BaseTest;

import java.util.Arrays;
import java.util.Random;

public class RegistrationScreen extends BaseTest {

    // Common Elements

    @iOSXCUITFindBy(accessibility = "lifepoints-Word-black")
    @AndroidFindBy(id = "")
    WebElement registration_screen_lp_logo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen_signIn_button;

    @iOSXCUITFindBy(accessibility = "BACK")
    @AndroidFindBy(id = "")
    WebElement registration_screen_back_button;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen_next_button;

    @iOSXCUITFindBy(accessibility = "Progress")
    @AndroidFindBy(id = "")
    WebElement registration_screen_bar;

    // #############################################################################################
    // Let's Get Started Screen

    @iOSXCUITFindBy(accessibility = "1 of 5")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_number;

    @iOSXCUITFindBy(accessibility = "LET'S GET STARTED")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_title;

    @iOSXCUITFindBy(accessibility = "Sign up is completely free.")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_text;

    @iOSXCUITFindBy(accessibility = "First Name")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_name;

    @iOSXCUITFindBy(accessibility = "Surname")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_surname;

    @iOSXCUITFindBy(accessibility = "Email Address")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_email;

    @iOSXCUITFindBy(accessibility = "Confirm Email Address")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_confirm_email;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_name_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_surname_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_email_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_confirmEmail_error;

    @iOSXCUITFindBy(accessibility = "Enter First Name")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_name_placeholder;

    @iOSXCUITFindBy(accessibility = "Enter Surname")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_surname_placeholder;

    @iOSXCUITFindBy(accessibility = "Enter Email Address")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_email_placeholder;

    @iOSXCUITFindBy(accessibility = "Re-Enter Email Address")
    @AndroidFindBy(id = "")
    WebElement registration_screen1_confirmEmail_placeholder;

    // #############################################################################################
    // Create a Password Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_number;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_seePassword;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_seeConfirmedPassword;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_password;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_confirmPassword;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_condition1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_condition2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_condition3;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_condition4;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_condition5;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_check1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_check2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_check3;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_check4;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_check5;

    @iOSXCUITFindBy(accessibility = "textinput_error")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_password_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_confirmPassword_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_password_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen2_reEnterPassword_placeholder;

    // #############################################################################################
    // Start Your Profile Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_number;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_sex_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_sex_alertController;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_male_radioButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_male_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_female_radioButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_female_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_gender_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_gender_alertController;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_gender_dropdown;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_dateOfBirth_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_day_field;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_month_field;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_year_field;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_sex_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_gender_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_dateOfBirth_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_sex_info;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_gender_info;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_dropdown;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_male;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_female;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_nonBinary;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_selfIdentify;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_selectGender_preferNotToSay;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_day_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_month_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen3_year_placeholder;

    // #############################################################################################
    // Address Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_number;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_city;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_state;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_postcode;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine1_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine2_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_city_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_state_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_postcode_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine1_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_addressLine2_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_city_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_postcode_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_state_dropdown_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_state_dropdown_option;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen4_state_dropdown_search;

    // #############################################################################################
    // Terms & Conditions Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_number;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_text1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_text2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_checkBox1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_checkBox2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_checkBox3;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_checkBox4;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_condition1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_condition2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_condition3;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_condition4;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_us_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_panelPrivacyPolicy_hyperlink;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_membershipTermsConditions_hyperlink;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_RewardsProgramTerms_hyperlink;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_screen5_cookiesPolicy_hyperlink;

    // #############################################################################################
    // Almost There! Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registrationComplete_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registrationComplete_text1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registrationComplete_text2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registrationComplete_text3;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registrationComplete_button;

    // #############################################################################################
    // Resend Email Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_text1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_text2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_emailAddress;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_submitButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_email_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_resendEmailScreen_emailAddress_placeholder;

    // #############################################################################################
    // All Set! Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_allSetScreen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement registration_allSetScreen_text;

    // #############################################################################################
    // Account Already Created Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement accountAlreadyCreated_popup;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement accountAlreadyCreated_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement accountAlreadyCreated_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement accountAlreadyCreated_popup_button;

    // #############################################################################################
    // HTTP Responses Screen

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement http_popup;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement http_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement http_popup_button;

    // #############################################################################################
    // General commands

    public RegistrationScreen checkLogoRegistrationScreen() throws Exception {
        if (displayed(registration_screen_lp_logo) == false) {
            throw new Exception("The LifePoints Logo is not displayed on the registration screen");
        }
        return this;
    }

    public SignInScreen goToSignInScreen() {
        clickElement(registration_screen_signIn_button);
        return new SignInScreen();
    }

    public RegistrationScreen goBack() {
        clickElement(registration_screen_back_button);
        return this;
    }

    public RegistrationScreen goNext() {
        clickElement(registration_screen_next_button);
        return this;
    }

//    public RegistrationScreen checkProgressBar(){
//        registration_screen_bar.getAttribute("");
//        return this;
//    }

    public RegistrationScreen checkRegistrationGeneralScreenTranslations() throws Exception {
        WebElement texts[] = {registration_screen_signIn_button, registration_screen_back_button, registration_screen_next_button};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_screen_signIn_button.getText().compareTo() != 0) {
//            throw new Exception("The Sign In button text on the registration screens do not match the translation file");
//        }
//        if (registration_screen_back_button.getText().compareTo() != 0) {
//            throw new Exception("The Back button text on the registration screens do not match the translation file");
//        }
//        if (registration_screen_next_button.getText().compareTo() != 0) {
//            throw new Exception("The Next button text on the registration screens do not match the translation file");
//        }
        return this;
    }

    // #############################################################################################
    // Screen 1

//    public boolean checkProgress1() {
//        if (registration_screen1_number.getText().compareTo() !=) {
//            return false;
//        } else {
//            return true;
//        }
//    }

    public RegistrationScreen isTheBackButtonClickable() {
        registration_screen_back_button.getAttribute("state");
        return this;
    }

    public RegistrationScreen enterName(String Name) {
        enterText(registration_screen1_name, Name);
        return this;
    }

    public RegistrationScreen enterLastName(String Surname) {
        enterText(registration_screen1_surname, Surname);
        return this;
    }

    public RegistrationScreen enterEmailAddress(String emailAddress) {
        enterText(registration_screen1_email, emailAddress);
        return this;
    }

    public RegistrationScreen confirmEmailAddress(String confirmEmailAddress) {
        enterText(registration_screen1_confirm_email, confirmEmailAddress);
        return this;
    }

    public RegistrationScreen checkRegistrationScreen1ErrorsTranslation() throws Exception {
        WebElement texts[] = {registration_screen1_name_error, registration_screen1_surname_error, registration_screen1_email_error, registration_screen1_confirmEmail_error};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        clickElement(registration_screen_next_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public RegistrationScreen checkRegistrationScreenNameError(String expectedError) throws Exception {
//        if (getNameError().compareTo() != 0) {
//            throw new Exception("The name error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

//    public RegistrationScreen checkRegistrationScreenLastNameError(String expectedError) throws Exception {
//        if (getLastNameError().compareTo() != 0) {
//            throw new Exception("The last name error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenEmailAddressError(String expectedError) throws Exception {
//        if (getEmailAddressError().compareTo() != 0) {
//            throw new Exception("The email address error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenConfirmedEmailAddressError(String expectedError) throws Exception {
//        if (getConfirmEmailAddressError().compareTo() != 0) {
//            throw new Exception("The confirmed email address error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

    public RegistrationScreen emptyNameField() {
        emptyField(registration_screen1_name);
        return this;
    }

    public RegistrationScreen emptyLastNameField() {
        emptyField(registration_screen1_surname);
        return this;
    }

    public RegistrationScreen emptyEmailField() {
        emptyField(registration_screen1_email);
        return this;
    }

    public RegistrationScreen emptyConfirmEmailField() {
        emptyField(registration_screen1_confirm_email);
        return this;
    }

    public RegistrationScreen checkRegistrationScreen1Translations() throws Exception {
        WebElement texts[] = {registration_screen1_title, registration_screen1_text, registration_screen1_name, registration_screen1_surname, registration_screen1_email,
                registration_screen1_confirm_email};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
        //        if (registration_screen1_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the 1st registration screen do not match the translation file");
//        }
//        if (registration_screen1_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the 1st registration screen do not match the translation file");
//        }
//        if (registration_screen1_name.getText().compareTo() != 0) {
//            throw new Exception("The name text on the 1st registration screen do not match the translation file");
//        }
//        clickElement(registration_screen1_name);
//        if (registration_screen1_name_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The name placeholder on the 1st registration screen do not match the translation file");
//        }
//        if (registration_screen1_surname.getText().compareTo() != 0) {
//            throw new Exception("The last name text on the 1st registration screen do not match the translation file");
//        }
//        clickElement(registration_screen1_surname);
//        if (registration_screen1_surname_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The last name placeholder on the 1st registration screen do not match the translation file");
//        }
//        if (registration_screen1_email.getText().compareTo() != 0) {
//            throw new Exception("The email text on the 1st registration screen do not match the translation file");
//        }
//        clickElement(registration_screen1_email);
//        if (registration_screen1_email_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email placeholder on the 1st registration screen do not match the translation file");
//        }
//        if (registration_screen1_confirm_email.getText().compareTo() != 0) {
//            throw new Exception("The confirm email text on the 1st registration screen do not match the translation file");
//        }
//        clickElement(registration_screen1_confirm_email);
//        if (registration_screen1_confirmEmail_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The confirm email placeholder on the 1st registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkRegistrationScreen1PlaceholderTranslations() throws Exception {
        WebElement field[] = {registration_screen1_name, registration_screen1_surname, registration_screen1_email, registration_screen1_confirm_email};
        WebElement texts[] = {registration_screen1_name_placeholder, registration_screen1_surname_placeholder, registration_screen1_email_placeholder,
                registration_screen1_confirmEmail_placeholder};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    // #############################################################################################
    // Screen 2

    public RegistrationScreen enterNewPassword(String newPassword) {
        enterText(registration_screen2_password, newPassword);
        return this;
    }

//    public RegistrationScreen emptyNewPassword() {
//        emptyField(registration_screen2_password);
//        return this;
//    }

    public RegistrationScreen enterConfirmPassword(String newPassword) {
        enterText(registration_screen2_confirmPassword, newPassword);
        return this;
    }

//    public RegistrationScreen emptyNewPassword() {
//        emptyField(registration_screen2_confirmPassword);
//        return this;
//    }

//    public boolean checkProgress2() {
//        if (registration_screen2_number.getText().compareTo() !=) {
//            return false;
//        } else {
//            return true;
//        }
//    }

    public RegistrationScreen seePassword() {
        clickElement(registration_screen2_seePassword);
        return this;
    }

    public RegistrationScreen seeConfirmPassword() {
        clickElement(registration_screen2_seeConfirmedPassword);
        return this;
    }

    public RegistrationScreen checkRegistrationScreen2ErrorsTranslation(String expectedError) throws Exception {
        WebElement texts[] = {registration_screen2_password_error, registration_screen2_confirmPassword_error};
        String trans[] = {" ", " "};
        clickElement(registration_screen_next_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public RegistrationScreen checkRegistrationScreenPasswordError(String expectedError) throws Exception {
//        if (getPasswordError().compareTo() != 0) {
//            throw new Exception("The new password error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenConfirmPasswordError(String expectedError) throws Exception {
//        if (getConfirmPasswordError().compareTo() != 0) {
//            throw new Exception("The confirmed password error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

    public RegistrationScreen getRequirement1Status() {
        registration_screen2_check1.getAttribute("status");
        return this;
    }

    public RegistrationScreen getRequirement2Status() {
        registration_screen2_check2.getAttribute("status");
        return this;
    }

    public RegistrationScreen getRequirement3Status() {
        registration_screen2_check3.getAttribute("status");
        return this;
    }

    public RegistrationScreen getRequirement4Status() {
        registration_screen2_check4.getAttribute("status");
        return this;
    }

    public RegistrationScreen getRequirement5Status() {
        registration_screen2_check5.getAttribute("status");
        return this;
    }

    public RegistrationScreen checkRegistrationScreen2Translations() throws Exception {
        WebElement texts[] = {registration_screen2_title, registration_screen2_text, registration_screen2_password, registration_screen2_confirmPassword,
                registration_screen2_condition1, registration_screen2_condition2, registration_screen2_condition3, registration_screen2_condition4,
                registration_screen2_condition5};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_screen2_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_password.getText().compareTo() != 0) {
//            throw new Exception("The password text on the 2nd registration screen do not match the translation file");
//        }
//        clickElement(registration_screen2_password);
//        if (registration_screen2_password_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The password placeholder on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_confirmPassword.getText().compareTo() != 0) {
//            throw new Exception("The confirm password text on the 2nd registration screen do not match the translation file");
//        }
//        clickElement(registration_screen2_confirmPassword);
//        if (registration_screen2_reEnterPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The confirm password placeholder on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_condition1.getText().compareTo() != 0) {
//            throw new Exception("The 1st condition text on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_condition2.getText().compareTo() != 0) {
//            throw new Exception("The 2nd condition text on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_condition3.getText().compareTo() != 0) {
//            throw new Exception("The 3rd condition text on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_condition4.getText().compareTo() != 0) {
//            throw new Exception("The 4th condition text on the 2nd registration screen do not match the translation file");
//        }
//        if (registration_screen2_condition5.getText().compareTo() != 0) {
//            throw new Exception("The 5th condition text on the 2nd registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkRegistrationScreen2PlaceholdersTranslations() throws Exception {
        WebElement field[] = {registration_screen2_password, registration_screen2_confirmPassword};
        WebElement texts[] = {registration_screen2_password_placeholder, registration_screen2_reEnterPassword_placeholder};
        String trans[] = {" ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    // #############################################################################################
    // Screen 3


//    public boolean checkProgress3() {
//        if (registration_screen3_number.getText().compareTo() !=) {
//            return false;
//        } else {
//            return true;
//        }
//    }

    public RegistrationScreen selectMaleSex() {
        clickElement(registration_screen3_male_radioButton);
        return this;
    }

    public RegistrationScreen selectFemaleSex() {
        clickElement(registration_screen3_female_radioButton);
        return this;
    }

    public RegistrationScreen readSexAlertController() {
        clickElement(registration_screen3_sex_alertController);
        return this;
    }

    public RegistrationScreen readGenderAlertController() {
        clickElement(registration_screen3_gender_info);
        return this;
    }

    public RegistrationScreen closeSexAlertController() {
        clickElement(registration_screen3_gender_info);
        return this;
    }

    public RegistrationScreen closeGenderAlertController() {
        clickElement(registration_screen3_gender_alertController);
        return this;
    }

    public RegistrationScreen openGenderDropDown() {
        clickElement(registration_screen3_gender_dropdown);
        return this;
    }

    public RegistrationScreen closeGenderDropDown() {
        clickElement(registration_screen3_dateOfBirth_title);
        return this;
    }

    public RegistrationScreen checkGenderDropDown() throws Exception {
        if (displayed(registration_screen3_selectGender_title) == true) {
            return this;
        } else {
            throw new Exception("The gender dropdown on the registration screen is not displayed");
        }
    }

    public RegistrationScreen selectGenderOption(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            clickElement(registration_screen3_selectGender_male);
        }
        if (gender.equalsIgnoreCase("female")) {
            clickElement(registration_screen3_selectGender_female);
        }
        if (gender.equalsIgnoreCase("non-binary or gender fluid")) {
            clickElement(registration_screen3_selectGender_nonBinary);
        }
        if (gender.equalsIgnoreCase("i prefer to self identify")) {
            clickElement(registration_screen3_selectGender_selfIdentify);
        }
        if (gender.equalsIgnoreCase("prefer not to say")) {
            clickElement(registration_screen3_selectGender_preferNotToSay);
        }
        return this;
    }

//    public RegistrationScreen checkGenderOptionTranslations(String gender) {
//        // to be completed
//        return this;
//    }

    public RegistrationScreen enterDay(String day) {
        enterText(registration_screen3_day_field, day);
        return this;
    }

    public RegistrationScreen enterMonth(String month) {
        enterText(registration_screen3_month_field, month);
        return this;
    }

    public RegistrationScreen enterYear(String year) {
        enterText(registration_screen3_year_field, year);
        return this;
    }

//    public RegistrationScreen emptyDay() {
//        emptyField(registration_screen3_day_field);
//        return this;
//    }

//    public RegistrationScreen emptyMonth() {
//        emptyField(registration_screen3_month_field);
//        return this;
//    }

//    public RegistrationScreen emptyYear() {
//        emptyField(registration_screen3_year_field);
//        return this;
//    }

    public RegistrationScreen checkRegistrationScreen3ErrorsTranslations() throws Exception {
        WebElement texts[] = {registration_screen3_sex_error, registration_screen3_gender_error, registration_screen3_dateOfBirth_error};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        clickElement(registration_screen_next_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public RegistrationScreen checkRegistrationScreenSexError(String expectedError) throws Exception {
//        if (getSexError().compareTo() != 0) {
//            throw new Exception("The sex error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

//    public RegistrationScreen checkRegistrationScreenGenderError(String expectedError) throws Exception {
//        if (getGenderError().compareTo() != 0) {
//            throw new Exception("The gender error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

//    public RegistrationScreen checkRegistrationScreenDOBError(String expectedError) throws Exception {
//        if (getDOBError().compareTo() != 0) {
//            throw new Exception("The Date Of Birth error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

    public RegistrationScreen checkRegistrationScreen3Translations() throws Exception {
        WebElement texts[] = {registration_screen3_title, registration_screen3_text, registration_screen3_sex_title, registration_screen3_gender_title,
                registration_screen3_dateOfBirth_title, registration_screen3_day_field, registration_screen3_month_field, registration_screen3_year_field};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_screen3_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_sex_title.getText().compareTo() != 0) {
//            throw new Exception("The sex title on the 3rd registration screen do not match the translation file");
//        }
//        if (displayed(registration_screen3_gender_title) && registration_screen3_gender_title.getText().compareTo() != 0) {
//            throw new Exception("The gender title on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_dateOfBirth_title.getText().compareTo() != 0) {
//            throw new Exception("The date of birth title on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_day_field.getText().compareTo() != 0) {
//            throw new Exception("The day text on the 3rd registration screen do not match the translation file");
//        }
//        clickElement(registration_screen3_day_field);
//        if (registration_screen3_day_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The day placeholder on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_month_field.getText().compareTo() != 0) {
//            throw new Exception("The month text on the 3rd registration screen do not match the translation file");
//        }
//        clickElement(registration_screen3_month_field);
//        if (registration_screen3_month_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The month placeholder on the 3rd registration screen do not match the translation file");
//        }
//        if (registration_screen3_year_field.getText().compareTo() != 0) {
//            throw new Exception("The year text on the 3rd registration screen do not match the translation file");
//        }
//        clickElement(registration_screen3_year_field);
//        if (registration_screen3_year_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The year placeholder on the 3rd registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkRegistrationScreen3PlaceholderTranslations() throws Exception {
        WebElement field[] = {registration_screen3_day_field, registration_screen3_month_field, registration_screen3_year_field};
        WebElement texts[] = {registration_screen3_day_placeholder, registration_screen3_month_placeholder, registration_screen3_year_placeholder};
        String trans[] = {" ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    // #############################################################################################
    // Screen 4

//    public boolean checkProgress4() {
//        if (registration_screen4_number.getText().compareTo() !=) {
//            return false;
//        } else {
//            return true;
//        }
//    }

    public RegistrationScreen enterAddressLine1(String addressLine) {
        enterText(registration_screen4_addressLine1, addressLine);
        return this;
    }

    public RegistrationScreen enterAddressLine2(String addressLine) {
        enterText(registration_screen4_addressLine2, addressLine);
        return this;
    }

    public RegistrationScreen enterCity(String city) {
        enterText(registration_screen4_city, city);
        return this;
    }

    public RegistrationScreen enterPostcode(String postcode) {
        enterText(registration_screen4_postcode, postcode);
        return this;
    }

    public RegistrationScreen openStateDropdown() {
        clickElement(registration_screen4_state);
        return this;
    }

//    public RegistrationScreen checkStateDropdown() throws Exception {
//        if (displayed(registration_screen4_state_dropdown_title) == false) {
//            throw new Exception("The state dropdown is not opening on the registration screen");
//        }
//        return this;
//    }

    public RegistrationScreen searchState(String state) {
        enterText(registration_screen4_state_dropdown_search, state);
        clickElement(registration_screen4_state_dropdown_option);
        return this;
    }

    public RegistrationScreen selectState() {
        Select state = new Select(registration_screen4_state_dropdown_option);
        Random random = new Random();
        state.selectByIndex(random.nextInt(5));
        return this;
    }

    public RegistrationScreen checkRegistrationScreen4ErrorsTranslations() throws Exception {
        WebElement texts[] = {registration_screen4_addressLine1_error, registration_screen4_addressLine2_error, registration_screen4_city_error,
                registration_screen4_postcode_error, registration_screen4_state_error};
        String trans[] = {" ", " ", " ", " ", " "};
        clickElement(registration_screen_next_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public RegistrationScreen checkRegistrationScreenAddressLine1Error(String expectedError) throws Exception {
//        if (getAddressLine1Error().compareTo() != 0) {
//            throw new Exception("The address line 1 error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

//    public RegistrationScreen checkRegistrationScreenAddressLine2Error(String expectedError) throws Exception {
//        if (getAddressLine2Error().compareTo() != 0) {
//            throw new Exception("The address line 2 error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenCityError(String expectedError) throws Exception {
//        if (getCityError().compareTo() != 0) {
//            throw new Exception("The city error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenPostcodeError(String expectedError) throws Exception {
//        if (getPostcodeError().compareTo() != 0) {
//            throw new Exception("The postcode error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }


//    public RegistrationScreen checkRegistrationScreenStateError(String expectedError) throws Exception {
//        if (getStateError().compareTo() != 0) {
//            throw new Exception("The state error message on the registration screen do not match the translation file");
//        }
//        return this;
//    }

    public RegistrationScreen checkRegistrationScreen4Translations() throws Exception {
        WebElement texts[] = {registration_screen4_title, registration_screen4_text, registration_screen4_addressLine1, registration_screen4_addressLine2,
                registration_screen4_city, registration_screen4_postcode, registration_screen4_state};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_screen4_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_addressLine1.getText().compareTo() != 0) {
//            throw new Exception("The address line 1 text on the 4th registration screen do not match the translation file");
//        }
//        clickElement(registration_screen4_addressLine1);
//        if (registration_screen4_addressLine1_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The address line 1 placeholder on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_addressLine2.getText().compareTo() != 0) {
//            throw new Exception("The address line 2 text on the 4th registration screen do not match the translation file");
//        }
//        clickElement(registration_screen4_addressLine2);
//        if (registration_screen4_addressLine2_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The address line 2 placeholder on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_city.getText().compareTo() != 0) {
//            throw new Exception("The city text on the 4th registration screen do not match the translation file");
//        }
//        clickElement(registration_screen4_city);
//        if (registration_screen4_city_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The city placeholder on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_postcode.getText().compareTo() != 0) {
//            throw new Exception("The postcode text on the 4th registration screen do not match the translation file");
//        }
//        clickElement(registration_screen4_postcode);
//        if (registration_screen4_postcode_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The postcode placeholder on the 4th registration screen do not match the translation file");
//        }
//        if (registration_screen4_state.getText().compareTo() != 0) {
//            throw new Exception("The state dropdown text on the 4th registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkRegistrationScreen4PlaceholderTranslations() throws Exception {
        WebElement field[] = {registration_screen4_addressLine1, registration_screen4_addressLine2, registration_screen4_city, registration_screen4_postcode};
        WebElement texts[] = {registration_screen4_addressLine1_placeholder, registration_screen4_addressLine2_placeholder, registration_screen4_city_placeholder,
                registration_screen4_postcode_placeholder};

        String trans[] = {" ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    // #############################################################################################
    // Screen 5

//    public boolean checkProgress5() {
//        if (registration_screen5_number.getText().compareTo() !=) {
//            return false;
//        } else {
//            return true;
//        }
//    }

    public RegistrationScreen isTheNextButtonClickable() {
        registration_screen_next_button.getAttribute("state");
        return this;
    }

    public RegistrationScreen checkTerm1() {
        clickElement(registration_screen5_checkBox1);
        return this;
    }

    public RegistrationScreen checkTerm2() {
        clickElement(registration_screen5_checkBox2);
        return this;
    }

    public RegistrationScreen checkTerm3() {
        clickElement(registration_screen5_checkBox3);
        return this;
    }

    public RegistrationScreen checkTerm4() {
        clickElement(registration_screen5_checkBox4);
        return this;
    }

    public RegistrationScreen usTermDisplayed() throws Exception {
        if (displayed(registration_screen5_us_text) == false) {
            throw new Exception("The US term and condition bottom text is not displayed on the Terms & Conditions screen of the registration");
        }
        return this;
    }

    public RegistrationScreen accessPanelPrivacyPolicyHyperlink() throws Exception {
        clickElement(registration_screen5_panelPrivacyPolicy_hyperlink);
        if (displayed(registration_screen5_title) == true) {
            throw new Exception("The Panel Privacy Policy Hyperlink of the Terms & Conditions screen of the Registration is not functional");
        }
        return this;
    }

    public RegistrationScreen accessMembershipTermsConditionsHyperlink() throws Exception {
        clickElement(registration_screen5_membershipTermsConditions_hyperlink);
        if (displayed(registration_screen5_title) == true) {
            throw new Exception("The Membership Terms & Conditions Hyperlink of the Terms & Conditions screen of the Registration is not functional");
        }
        return this;
    }

    public RegistrationScreen accessRewardsTermsConditionsHyperlink() throws Exception {
        clickElement(registration_screen5_RewardsProgramTerms_hyperlink);
        if (displayed(registration_screen5_title) == true) {
            throw new Exception("The Rewards Program Terms Hyperlink of the Terms & Conditions screen of the Registration is not functional");
        }
        return this;
    }

    public RegistrationScreen accessCookiesPolicyHyperlink() throws Exception {
        clickElement(registration_screen5_cookiesPolicy_hyperlink);
        if (displayed(registration_screen5_title) == true) {
            throw new Exception("The Cookies Policy Hyperlink of the Terms & Conditions screen of the Registration is not functional");
        }
        return this;
    }

    public RegistrationScreen checkTermsAndConditionsScreenTranslations() throws Exception {
        WebElement texts[] = {registration_screen5_title, registration_screen5_text1, registration_screen5_text2, registration_screen5_condition1,
                registration_screen5_condition2, registration_screen5_condition3, registration_screen5_condition4, registration_screen5_us_text};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_screen5_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_text1.getText().compareTo() != 0) {
//            throw new Exception("The first description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_text2.getText().compareTo() != 0) {
//            throw new Exception("The second description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_condition1.getText().compareTo() != 0) {
//            throw new Exception("The first requirement description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_condition2.getText().compareTo() != 0) {
//            throw new Exception("The second requirement description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_condition3.getText().compareTo() != 0) {
//            throw new Exception("The third requirement description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (registration_screen5_condition4.getText().compareTo() != 0) {
//            throw new Exception("The fourth requirement description on the Terms & Conditions registration screen do not match the translation file");
//        }
//        if (displayed(registration_screen5_us_text) && registration_screen5_us_text.getText().compareTo() != 0) {
//            throw new Exception("The us special text description on the Terms & Conditions registration screen do not match the translation file");
//        }
        return this;
    }

    // #############################################################################################
    // Registration Complete Screen

    public RegistrationScreen almostThereScreenDisplayed() throws Exception {
        if (displayed(registrationComplete_title) == false) {
            throw new Exception("The Almost There Screen did not open at the end of the registration process");
        }
        return this;
    }

    public RegistrationScreen resendEmail() {
        clickElement(registrationComplete_button);
        return this;
    }

    public RegistrationScreen checkAlmostThereScreenTranslations() throws Exception {
        WebElement texts[] = {registrationComplete_title, registrationComplete_text1, registrationComplete_text2, registrationComplete_text3, registrationComplete_button};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registrationComplete_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Almost There registration screen do not match the translation file");
//        }
//        if (registrationComplete_text1.getText().compareTo() != 0) {
//            throw new Exception("The first description on the Almost There registration screen do not match the translation file");
//        }
//        if (registrationComplete_text2.getText().compareTo() != 0) {
//            throw new Exception("The second description on the Almost There registration screen do not match the translation file");
//        }
//        if (registrationComplete_text3.getText().compareTo() != 0) {
//            throw new Exception("The third description on the Almost There registration screen do not match the translation file");
//        }
//        if (registrationComplete_button.getText().compareTo() != 0) {
//            throw new Exception("The resend email button text on the Almost There registration screen do not match the translation file");
//        }
        return this;
    }

    // #############################################################################################
    // Resend Email Screen

    public RegistrationScreen resendEmailEnterEmailAddress(String emailAddress) {
        enterText(registration_resendEmailScreen_emailAddress, emailAddress);
        return this;
    }

    public String getResendEmailAddressError() {
        return registration_resendEmailScreen_email_error.getText();
    }

    public RegistrationScreen checkRegistrationScreenResendEmailAddressError(String expectedError) throws Exception {
        clickElement(registration_resendEmailScreen_submitButton);
        checkErrorTranslation(registration_resendEmailScreen_email_error, "");
//        if (getResendEmailAddressError().compareTo() != 0) {
//            throw new Exception("The entered email address error message on the resend email registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkResendEmailScreenTranslations() throws Exception {
        WebElement texts[] = {registration_resendEmailScreen_title, registration_resendEmailScreen_text1, registration_resendEmailScreen_text2,
                registration_resendEmailScreen_emailAddress, registration_resendEmailScreen_submitButton};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_resendEmailScreen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Resend Email registration screen do not match the translation file");
//        }
//        if (registration_resendEmailScreen_text1.getText().compareTo() != 0) {
//            throw new Exception("The first description on the Resend Email registration screen do not match the translation file");
//        }
//        if (registration_resendEmailScreen_text2.getText().compareTo() != 0) {
//            throw new Exception("The second description on the Resend Email registration screen do not match the translation file");
//        }
//        if (registration_resendEmailScreen_emailAddress.getText().compareTo() != 0) {
//            throw new Exception("The email address text on the Resend Email registration screen do not match the translation file");
//        }
//        clickElement(registration_resendEmailScreen_emailAddress);
//        if (registration_resendEmailScreen_emailAddress_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The resend email text on the Resend Email registration screen do not match the translation file");
//        }
//        if (registration_resendEmailScreen_submitButton.getText().compareTo() != 0) {
//            throw new Exception("The submit button text on the Resend Email registration screen do not match the translation file");
//        }
        return this;
    }

    public RegistrationScreen checkResendEmailScreenPlaceholdersTranslations() throws Exception {
        checkPlaceholderTranslation(registration_resendEmailScreen_emailAddress, registration_resendEmailScreen_emailAddress_placeholder, "");
        return this;
    }

    // #############################################################################################
    // All Set! Screen

    public RegistrationScreen allSetPopUpDisplayed() throws Exception {
        if (displayed(registration_allSetScreen_title) == false) {
            throw new Exception("The All Set Popup did not after submitting the email address in the resend email registration screen");
        }
        return this;
    }

    public RegistrationScreen checkAllSetResendEmailScreenTranslations() throws Exception {
        WebElement texts[] = {registration_allSetScreen_title, registration_allSetScreen_text};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (registration_allSetScreen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the All Set - Resend Email registration screen do not match the translation file");
//        }
//        if (registration_allSetScreen_text.getText().compareTo() != 0) {
//            throw new Exception("The first description on the All Set - Resend Email registration screen do not match the translation file");
//        }
        return this;
    }

    // #############################################################################################
    // Account Already Created Popup

    public RegistrationScreen accountAlreadyCreatedPopupDisplayed() throws Exception {
        if (displayed(accountAlreadyCreated_popup) == false) {
            throw new Exception("The account already created popup did not show after completing the registration process");
        }
        return this;
    }

    public RegistrationScreen closeAccountAlreadyCreatedPopup() {
        clickElement(accountAlreadyCreated_popup_button);
        return this;
    }

    public RegistrationScreen checkAccountCreatedPopupTranslations() throws Exception {
        WebElement texts[] = {accountAlreadyCreated_popup_title, accountAlreadyCreated_popup_text};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (accountAlreadyCreated_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the account already created registration popup do not match the translation file");
//        }
//        if (accountAlreadyCreated_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The text on the account already created registration popup do not match the translation file");
//        }
        return this;
    }

    // #############################################################################################
    // HTTP Responses Screen

    public RegistrationScreen httpErrorTypePopupDisplayed() throws Exception {
        if (displayed(http_popup) == false) {
            throw new Exception("The http error type popup did not show after completing the registration process");
        }
        return this;
    }

    public RegistrationScreen closeHttpErrorTypePopup() {
        clickElement(http_popup_button);
        return this;
    }

    //
    public RegistrationScreen checkHttpErrorTypePopupTranslations() throws Exception {
        WebElement texts[] = {http_popup_text};
        String trans[] = {" "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (http_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The text on the http error type registration popup do not match the translation file");
//        }
        return this;
    }
}
