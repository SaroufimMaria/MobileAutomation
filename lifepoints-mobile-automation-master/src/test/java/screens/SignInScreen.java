package screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class SignInScreen extends BaseTest {

    // SIGN IN SCREEN

    @iOSXCUITFindBy(accessibility = "login_image")
    @AndroidFindBy(id = "login_image")
    WebElement lifepoints_title;

    @iOSXCUITFindBy(accessibility = "login_title")
    @AndroidFindBy(id = "start_earning_title")
    WebElement signIn_screen_title;

    @iOSXCUITFindBy(accessibility = "login_description")
    @AndroidFindBy(id = "subtitle_main")
    WebElement signIn_screen_text;

    @iOSXCUITFindBy(accessibility = "email_editText")
    @AndroidFindBy(id = "email_editText")
    WebElement signIn_screen_email;

    @iOSXCUITFindBy(accessibility = "password_editText")
    @AndroidFindBy(id = "password_editText")
    WebElement signIn_screen_password;

    @iOSXCUITFindBy(accessibility = "login_button")
    @AndroidFindBy(id = "login_button")
    WebElement signIn_screen_signIn_button;

    @iOSXCUITFindBy(accessibility = "login_forgetPassword")
    @AndroidFindBy(id = "forget_password_text")
    WebElement signIn_screen_forgotPassword_button;

    @iOSXCUITFindBy(accessibility = "login_notMember")
    @AndroidFindBy(id = "sign_up_text")
    WebElement signIn_screen_signUp_button;

    @iOSXCUITFindBy(accessibility = "login_reportProblem")
    @AndroidFindBy(id = "contact_us_text")
    WebElement signIn_screen_reportProblem;

    @iOSXCUITFindBy(accessibility = "login_emailError")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_email_error;

    @iOSXCUITFindBy(accessibility = "login_passwordError")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_password_error;

    @iOSXCUITFindBy(accessibility = "close_image")
    WebElement signIn_screen_x_button;

    // LOGIN FAILED POPUP

    @iOSXCUITFindBy(accessibility = "errorPopup_dialog_title_Label")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_loginFailed_popup_title;

    @iOSXCUITFindBy(accessibility = "errorPopup_message_title_Label")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_loginFailed_popup_text;

    @iOSXCUITFindBy(accessibility = "errorPopup_button_1")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_loginFailed_popup_forgotPassword;

    @iOSXCUITFindBy(accessibility = "errorPopup_button_0")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_loginFailed_popup_TryAgain;

    @iOSXCUITFindBy(accessibility = "login_emailPlaceholder")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_email_placeholder;

    @iOSXCUITFindBy(accessibility = "login_passwordPlaceholder")
    @AndroidFindBy(id = "")
    WebElement signIn_screen_password_placeholder;

    // RESEND DOI

    @iOSXCUITFindBy(accessibility = "resendDOI_title")
    @AndroidFindBy(id = "")
    WebElement resendDOI_title;

    @iOSXCUITFindBy(accessibility = "resendDOI_text")
    @AndroidFindBy(id = "")
    WebElement resendDOI_text;

    @iOSXCUITFindBy(accessibility = "resendDOI_emailAddress")
    @AndroidFindBy(id = "")
    WebElement resendDOI_emailAddress;

    @iOSXCUITFindBy(accessibility = "resendDOI_submit_button")
    @AndroidFindBy(id = "")
    WebElement resendDOI_submit_button;

    @iOSXCUITFindBy(accessibility = "resendDOI_emailAddress_placeholder")
    @AndroidFindBy(id = "")
    WebElement resendDOI_emailAddress_placeholder;

    @iOSXCUITFindBy(accessibility = "textinput_error")
    @AndroidFindBy(id = "")
    WebElement resendDOI_emailAddress_error;

    @iOSXCUITFindBy(accessibility = "resendDOI_x_button")
    @AndroidFindBy(id = "")
    WebElement resendDOI_x_button;

    @iOSXCUITFindBy(accessibility = "resendDOI_text")
    @AndroidFindBy(id = "")
    WebElement resendDOI_allSet_title;

    @iOSXCUITFindBy(accessibility = "resendDOI_title")
    @AndroidFindBy(id = "")
    WebElement resendDOI_allSet_text;

    @iOSXCUITFindBy(accessibility = "resendDOI_x_button")
    @AndroidFindBy(id = "")
    WebElement resendDOI_allSet_x_button;

    public SignInScreen enterEmailAddress(String emailAddress) {
        enterText(signIn_screen_email, emailAddress);
        return this;
    }

    public SignInScreen enterPassword(String password) {
        enterText(signIn_screen_password, password);
        return this;
    }

    public DashboardScreen logIn() {
        clickElement(signIn_screen_signIn_button);
        return new DashboardScreen();
    }

//    public SignInScreen emptyEmailAddress() {
//        emptyField(signIn_screen_email);
//        return this;
//    }
//
//    public SignInScreen emptyPassword() {
//        emptyField(signIn_screen_password);
//        return this;
//    }

    public HelpCenterScreen SignInReportProblem() {
        clickElement(signIn_screen_reportProblem);
        return new HelpCenterScreen();
    }

    public ForgotPasswordScreen forgotPassword() {
        if (displayed(signIn_screen_loginFailed_popup_TryAgain) == true) {
            clickElement(signIn_screen_loginFailed_popup_forgotPassword);
        } else {
            clickElement(signIn_screen_forgotPassword_button);
        }
        return new ForgotPasswordScreen();
    }

    public SignInScreen SignInScreenErrorsTranslation() throws Exception {
        WebElement texts[] = {signIn_screen_email_error, signIn_screen_password_error};
        String trans[] = {" ", " "};
        clickElement(signIn_screen_signIn_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public SignInScreen checkSignInEmailError(String expectedError) throws Exception {
//        if (getSignInEmailError().compareTo() != 0) {
//            throw new Exception("The email error message on the sign in screen do not match the translation file");
//        }
//        return this;
//    }

//    public SignInScreen checkSignInPasswordError(String expectedError) throws Exception{
//        if(getSignInPasswordError().compareTo() != 0){
//            throw new Exception("The password error message on the sign in screen do not match the translation file");
//        }
//        return this;
//    }

    public SignUpScreen closeSignInScreen() {
        clickElement(signIn_screen_x_button);
        return new SignUpScreen();
    }

    public boolean checkSignInFailed() {
        if (displayed(signIn_screen_loginFailed_popup_text) == true) {
            return true;
        } else {
            return false;
        }
    }

    public SignInScreen closeSignInFailedPopup() {
        if (displayed(signIn_screen_loginFailed_popup_TryAgain) == true) {
            clickElement(signIn_screen_loginFailed_popup_TryAgain);
        }
        return this;
    }

    public SignUpScreen goToSignUpScreen() {
        clickElement(signIn_screen_signUp_button);
        return new SignUpScreen();
    }

    public SignInScreen checkLogoSignInScreen() throws Exception {
        if (displayed(lifepoints_title) == false) {
            throw new Exception("The LifePoints Logo is not displayed on the Sign In screen");
        }
        return this;
    }

    public SignInScreen checkSignInScreenTranslations() throws Exception {
        WebElement texts[] = {signIn_screen_email, signIn_screen_password, signIn_screen_title, signIn_screen_text,
                signIn_screen_forgotPassword_button, signIn_screen_signIn_button};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (signIn_screen_email.getText().compareTo() != 0) {
//            throw new Exception("The email address text on the Sign In screen do not match the translation file");
//        }
//        if (signIn_screen_password.getText().compareTo() != 0) {
//            throw new Exception("The password text on the Sign In screen do not match the translation file");
//        }
//        clickElement(signIn_screen_email);
//        if (signIn_screen_email_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email placeholder of the Sign In screen do not match the translation file");
//        }
//        clickElement(signIn_screen_password);
//        if (signIn_screen_password_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The password placeholder of the Sign In screen do not match the translation file");
//        }
//        if (signIn_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Sign In screen do not match the translation file");
//        }
//        if (signIn_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the Sign In screen do not match the translation file");
//        }
//        if (signIn_screen_forgotPassword_button.getText().compareTo() != 0) {
//            throw new Exception("The forgot password text-button on the Sign In screen do not match the translation file");
//        }
//        if (signIn_screen_signIn_button.getText().compareTo() != 0) {
//            throw new Exception("The sign-in text-button on the Sign In screen do not match the translation file");
//        }
        return this;
    }

    public SignInScreen checkSignInScreenPlaceholderTranslations() throws Exception {
        WebElement field[] = {signIn_screen_email, signIn_screen_password};
        WebElement texts[] = {signIn_screen_email_placeholder, signIn_screen_password_placeholder};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    public SignInScreen checkSignInScreenPopUpTranslations() throws Exception {
        WebElement texts[] = {signIn_screen_loginFailed_popup_title, signIn_screen_loginFailed_popup_text, signIn_screen_loginFailed_popup_forgotPassword,
                signIn_screen_loginFailed_popup_TryAgain};
        String trans[] = {" ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (signIn_screen_loginFailed_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the Sign In failed popup do not match the translation file");
//        }
//        if (signIn_screen_loginFailed_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The text of the Sign In failed popup do not match the translation file");
//        }
//        if (signIn_screen_loginFailed_popup_forgotPassword.getText().compareTo() != 0) {
//            throw new Exception("The forgot password text-button of the Sign In failed popup do not match the translation file");
//        }
//        if (signIn_screen_loginFailed_popup_TryAgain.getText().compareTo() != 0) {
//            throw new Exception("The try again text-button of the Sign In failed popup do not match the translation file");
//        }
        return this;
    }

    // RESEND DOI
    public boolean checkResendDOI() {
        waitForElementToAppear(resendDOI_title);
        if (displayed(resendDOI_title) == true) {
            return true;
        } else {
            return false;
        }
    }

    public SignInScreen enterResendDOIEmailAddress(String emailAddress) {
        enterText(resendDOI_emailAddress, emailAddress);
        return this;
    }

//    public SignInScreen emptyResendDOIEmailAddress() {
//        emptyField(resendDOI_emailAddress);
//        return this;
//    }

    public SignInScreen resendDOI() {
        clickElement(resendDOI_submit_button);
        return this;
    }

    public SignInScreen closeDOI() {
        clickElement(resendDOI_x_button);
        return this;
    }

    public String getResendDOIEmailError() {
        return resendDOI_emailAddress_error.getText();
    }

    public SignInScreen checkResendDOIEmailError() throws Exception {
        resendDOI();
        checkErrorTranslation(resendDOI_emailAddress_error, " ");
//        if (getResendDOIEmailError().compareTo() != 0) {
//            throw new Exception("The email error message on the resend DOI screen do not match the translation file");
//        }
        return this;
    }

    public boolean checkAllSetResendDOI() {
        waitForElementToAppear(resendDOI_allSet_title);
        if (displayed(resendDOI_allSet_title)) {
            return true;
        } else {
            return false;
        }
    }

    public SignInScreen closeAllSetDOI() {
        clickElement(resendDOI_allSet_x_button);
        return this;
    }

    public SignInScreen checkResendDOIPopupTranslations() throws Exception {
        WebElement texts[] = {resendDOI_emailAddress, resendDOI_title, resendDOI_text, resendDOI_submit_button};
        String trans[] = {" ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (resendDOI_emailAddress.getText().compareTo() != 0) {
//            throw new Exception("The email address text on the resend DOI popup do not match the translation file");
//        }
//        clickElement(resendDOI_emailAddress);
//        if (resendDOI_emailAddress_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email address placeholder of the resend DOI popup do not match the translation file");
//        }
//        if (resendDOI_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the resend DOI popup do not match the translation file");
//        }
//        if (resendDOI_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the resend DOI popup do not match the translation file");
//        }
//        if (resendDOI_submit_button.getText().compareTo() != 0) {
//            throw new Exception("The submit text-button on the resend DOI popup do not match the translation file");
//        }
        return this;
    }

    public SignInScreen checkResendDOIPopupPlaceholderTranslations() throws Exception {
        checkPlaceholderTranslation(resendDOI_emailAddress, resendDOI_emailAddress_placeholder, " ");
        return this;
    }

    public SignInScreen checkResendDOIAllSetPopupTranslations() throws Exception {
        WebElement texts[] = {resendDOI_allSet_title, resendDOI_allSet_text};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (resendDOI_allSet_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the All Set DOI popup do not match the translation file");
//        }
//        if (resendDOI_allSet_text.getText().compareTo() != 0) {
//            throw new Exception("The description of the All Set DOI popup do not match the translation file");
//        }
        return this;
    }

}