package screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class ResetPasswordScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "lifepoints-logo-nav")
    @AndroidFindBy(id = "menu_image")
    WebElement resetPassword_screen_lp_logo;

    @iOSXCUITFindBy(accessibility = "change_password_title_text")
    @AndroidFindBy(id = "reset_password_title")
    WebElement resetPassword_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "reset_password_text")
    WebElement resetPassword_screen_text1;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "password_req_text")
    WebElement resetPassword_screen_text2;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "new_password_editText")
    WebElement resetPassword_screen_password;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "reEnter_password_editText")
    WebElement resetPassword_screen_confirm_password;

    @iOSXCUITFindBy(accessibility = "forget_password_button")
    @AndroidFindBy(id = "reset_password_button")
    WebElement resetPassword_screen_submit_button;

//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "contact_us_text")
//    WebElement resetPassword_screen_reportProblem;

    @iOSXCUITFindBy(accessibility = "close_image")
    WebElement resetPassword_screen_x_button;

    @iOSXCUITFindBy(accessibility = "email_editText")
    @AndroidFindBy(id = "")
    WebElement resetPassword_screen_password_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement resetPassword_screen_confirm_password_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement resetPassword_screen_password_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement resetPassword_screen_confirm_password_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "alertTitle")
    WebElement resetPassword_screen_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "message")
    WebElement resetPassword_screen_popup_text;

    @AndroidFindBy(id = "button1")
    WebElement resetPassword_screen_popup_ok_button;

    public ResetPasswordScreen enterNewPassword(String newPassword) {
        enterText(resetPassword_screen_password, newPassword);
        return this;
    }

    public ResetPasswordScreen emptyNewPassword() {
        emptyField(resetPassword_screen_password);
        return this;
    }

    public ResetPasswordScreen enterConfirmNewPassword(String confirmNewPassword) {
        enterText(resetPassword_screen_confirm_password, confirmNewPassword);
        return this;
    }

    public ResetPasswordScreen emptyConfirmNewPassword() {
        emptyField(resetPassword_screen_confirm_password);
        return this;
    }

    public SignInScreen resetPassword() {
        clickElement(resetPassword_screen_submit_button);
        return new SignInScreen();
    }

//    public HelpCenterScreen resetPasswordReportProblem() {
//        clickElement(resetPassword_screen_reportProblem);
//        return new HelpCenterScreen();
//    }

    public ResetPasswordScreen checkResetPasswordErrorsTranslation() throws Exception {
        WebElement texts[] = {resetPassword_screen_password_error, resetPassword_screen_confirm_password_error};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        clickElement(resetPassword_screen_submit_button);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public ResetPasswordScreen checkResetPasswordNewPasswordError(String expectedError) throws Exception {
//        if (getResetPasswordNewPasswordError().compareTo() != 0) {
//            throw new Exception("The new password error message on the reset password screen do not match the translation file");
//        }
//        return this;
//    }

//    public ResetPasswordScreen checkResetPasswordConfirmPasswordError(String expectedError) throws Exception{
//        if(getResetPasswordConfirmPasswordError().compareTo() != 0){
//            throw new Exception("The confirm password error message on the reset password screen do not match the translation file");
//        }
//        return this;
//    }

    public SignInScreen closeResetPasswordScreen() {
        clickElement(resetPassword_screen_x_button);
        return new SignInScreen();
    }

    public boolean checkSignInFailed() {
        if (displayed(resetPassword_screen_lp_logo) == true) {
            return true;
        } else {
            return false;
        }
    }

    // Android
    public SignInScreen closeResetPasswordPopup() {
        if (displayed(resetPassword_screen_popup_ok_button) == true) {
            clickElement(resetPassword_screen_popup_ok_button);
        }
        return new SignInScreen();
    }

    public ResetPasswordScreen checkLogoResetPasswordScreen() throws Exception {
        if (displayed(resetPassword_screen_lp_logo) == false) {
            throw new Exception("The LifePoints Logo is not displayed on the Reset Password screen");
        }
        return this;
    }

    public ResetPasswordScreen checkResetPasswordScreenTranslations() throws Exception {
        WebElement texts[] = {resetPassword_screen_title, resetPassword_screen_text1, resetPassword_screen_text2, resetPassword_screen_password, resetPassword_screen_submit_button};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (resetPassword_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Reset Password screen do not match the translation file");
//        }
//        if (resetPassword_screen_text1.getText().compareTo() != 0) {
//            throw new Exception("The first description on the Reset Password screen do not match the translation file");
//        }
//        if (resetPassword_screen_text2.getText().compareTo() != 0) {
//            throw new Exception("The second description on the Reset Password screen do not match the translation file");
//        }
//        if (resetPassword_screen_password.getText().compareTo() != 0) {
//            throw new Exception("The password text on the Reset Password screen do not match the translation file");
//        }
//        clickElement(resetPassword_screen_password);
//        if (resetPassword_screen_password_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The password placeholder on the Reset Password do not match the translation file");
//        }
//        clickElement(resetPassword_screen_confirm_password);
//        if (resetPassword_screen_confirm_password_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The confirm password placeholder of the Reset Password screen do not match the translation file");
//        }
//        if (resetPassword_screen_submit_button.getText().compareTo() != 0) {
//            throw new Exception("The submit text-button of the Reset Password screen do not match the translation file");
//        }
        return this;
    }

    public ResetPasswordScreen checkResetPasswordScreenPlaceholderTranslations() throws Exception {
        WebElement field[] = {resetPassword_screen_password, resetPassword_screen_confirm_password};
        WebElement texts[] = {resetPassword_screen_password_placeholder, resetPassword_screen_confirm_password_placeholder};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

    public ResetPasswordScreen checkResetPasswordScreenPopUpTranslations() throws Exception {
        WebElement texts[] = {resetPassword_screen_popup_title, resetPassword_screen_popup_text};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (resetPassword_screen_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the reset password Success popup do not match the translation file");
//        }
//        if (resetPassword_screen_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The text of the reset password Success popup do not match the translation file");
//        }
        return this;
    }

}
