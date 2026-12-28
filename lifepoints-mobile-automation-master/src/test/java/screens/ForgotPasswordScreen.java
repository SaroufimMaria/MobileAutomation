package screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class ForgotPasswordScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "forget_password_text")
    @AndroidFindBy(id = "forget_password_title")
    WebElement forgotPassword_screen_title;

    @iOSXCUITFindBy(accessibility = "forgot_password_description") // line 1
    @AndroidFindBy(id = "forget_first_password_text")
    WebElement forgotPassword_screen_text;

    @iOSXCUITFindBy(accessibility = "forgot_password_description") // line 2
    @AndroidFindBy(id = "forget_second_password_text")
    WebElement forgotPassword_screen_text2;

    @iOSXCUITFindBy(accessibility = "email_editText")
    @AndroidFindBy(id = "email_editText")
    WebElement forgotPassword_screen_email;

    @iOSXCUITFindBy(accessibility = "email_placeholder")
    @AndroidFindBy(id = "")
    WebElement forgotPassword_screen_email_placeholder;

    @iOSXCUITFindBy(accessibility = "forget_password_button")
    @AndroidFindBy(id = "forget_password_button")
    WebElement forgotPassword_screen_button;

    @iOSXCUITFindBy(accessibility = "contact_us_text")
    @AndroidFindBy(id = "contact_us_text")
    WebElement forgotPassword_screen_reportProblem;

    @iOSXCUITFindBy(accessibility = "forget_password_image")
    @AndroidFindBy(id = "menu_image")
    WebElement forgotPassword_screen_LP_logo;

    @iOSXCUITFindBy(accessibility = "textinput_error")
    @AndroidFindBy(id = "textinput_error")
    WebElement forgotPassword_screen_email_error;

    @iOSXCUITFindBy(accessibility = "close_image")
    WebElement forgotPassword_screen_back_arrow;

    @iOSXCUITFindBy(accessibility = "confirmation_title")
    @AndroidFindBy(id = "alert_title_succ")
    WebElement forgotPassword_screen_popup_title;

    @iOSXCUITFindBy(accessibility = "confirmation_text")
    @AndroidFindBy(id = "confirmation_text")
    WebElement forgotPassword_screen_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "ok_button")
    WebElement forgotPassword_screen_ok_button;

    public ForgotPasswordScreen enterEmailAddress(String emailAddress) {
        enterText(forgotPassword_screen_email, emailAddress);
        return this;
    }

//    public ForgotPasswordScreen emptyEmailAddress(String emailAddress) {
//        emptyField(forgotPassword_screen_email);
//        return this;
//    }

    public ForgotPasswordScreen resetPassword() {
        clickElement(forgotPassword_screen_button);
        return this;
    }

    // iOS
    public SignInScreen closeForgotPasswordScreen() {
        clickElement(forgotPassword_screen_back_arrow);
        return new SignInScreen();
    }

    public HelpCenterScreen forgotPasswordReportProblem() {
        clickElement(forgotPassword_screen_reportProblem);
        return new HelpCenterScreen();
    }

    public ForgotPasswordScreen checkLogoForgotPasswordScreen() throws Exception {
        if (displayed(forgotPassword_screen_LP_logo) == false) {
            throw new Exception("The LifePoints Logo is not displayed on the Forgot Password screen");
        }
        return this;
    }

    public ForgotPasswordScreen checkForgotPasswordEmailError() throws Exception {
        clickElement(forgotPassword_screen_button);
        checkErrorTranslation(forgotPassword_screen_email_error, " ");
//        if (getForgotPasswordEmailError().compareTo() != 0) {
//            throw new Exception("The email error message on the Forgot Password screen do not match the translation file");
//        }
        return this;
    }

    public boolean checkResetPasswordAllSet() {
        if (displayed(forgotPassword_screen_popup_title)) {
            return true;
        } else {
            return false;
        }
    }

    public SignInScreen closeAllSetPopUp() {
        clickElement(forgotPassword_screen_ok_button);
        return new SignInScreen();
    }

    public ForgotPasswordScreen checkForgotPasswordScreenTranslations() throws Exception {
        WebElement texts[] = {forgotPassword_screen_popup_text, forgotPassword_screen_popup_title};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (forgotPassword_screen_email.getText().compareTo() != 0) {
//            throw new Exception("The email text of the Forgot Password screen do not match the translation file");
//        }
//        clickElement(forgotPassword_screen_email);
//        if (forgotPassword_screen_email_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email placeholder of the Forgot Password screen do not match the translation file");
//        }
//        if (forgotPassword_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the Forgot Password screen do not match the translation file");
//        }
//        if (forgotPassword_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The first description of the Forgot Password screen do not match the translation file");
//        }
//        if (forgotPassword_screen_text2.getText().compareTo() != 0) {
//            throw new Exception("The second description of the Forgot Password screen do not match the translation file");
//        }
//        if (forgotPassword_screen_button.getText().compareTo() != 0) {
//            throw new Exception("The reset password text-button of the Forgot Password screen do not match the translation file");
//        }
//        if (forgotPassword_screen_reportProblem.getText().compareTo() != 0) {
//            throw new Exception("The report a problem text of the Forgot Password screen do not match the translation file");
//        }
        return this;
    }


    public ForgotPasswordScreen checkForgotPasswordScreenPlaceholderTranslations() throws Exception {
        checkPlaceholderTranslation(forgotPassword_screen_email, forgotPassword_screen_email_placeholder, " ");
        return this;
    }


    public ForgotPasswordScreen checkAllSetPopUpTranslations() throws Exception {
        WebElement texts[] = {forgotPassword_screen_popup_text, forgotPassword_screen_popup_title};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (forgotPassword_screen_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The description of the All Set popup do not match the translation file");
//        }
//        if (forgotPassword_screen_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the All Set popup do not match the translation file");
//        }
        return this;
    }
}
