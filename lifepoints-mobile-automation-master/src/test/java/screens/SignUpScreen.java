package screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class SignUpScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "lifepoints-Word-black")
    @AndroidFindBy(id = "sign_up_image")
    WebElement lifepoints_title;

    @iOSXCUITFindBy(accessibility = "signup_title")
    @AndroidFindBy(id = "start_earning_title")
    WebElement signup_screen_title;

    @iOSXCUITFindBy(accessibility = "signup_description")
    @AndroidFindBy(id = "subtitle_main")
    WebElement signup_screen_text;

    @iOSXCUITFindBy(accessibility = "signup_emailTextfield")
    @AndroidFindBy(id = "email_editText_signUp")
    WebElement signup_screen_email;

    @iOSXCUITFindBy(accessibility = "signup_signup_button")
    @AndroidFindBy(id = "register_button")
    WebElement signup_screen_signUp_button;

    @iOSXCUITFindBy(accessibility = "signup_alreadyMember")
    @AndroidFindBy(id = "sign_in_text")
    WebElement signup_screen_signIn_button;

    @iOSXCUITFindBy(accessibility = "signup_emailPlaceholder")
    @AndroidFindBy(id = "")
    WebElement signup_screen_emailAddress_placeholder;

    @iOSXCUITFindBy(accessibility = "textinput_error")
    @AndroidFindBy(id = "textinput_error")
    WebElement signup_screen_email_error;

    public SignUpScreen enterEmailAddress(String emailAddress) {
        enterText(signup_screen_email, emailAddress);
        return this;
    }

//    public SignUpScreen emptyEmailAddress() {
//        emptyField(signup_screen_email);
//        return this;
//    }

    public RegistrationScreen startRegistration() {
        clickElement(signup_screen_signUp_button);
        return new RegistrationScreen();
    }

    public SignInScreen goToSignInScreen() {
        clickElement(signup_screen_signIn_button);
        return new SignInScreen();
    }

    public SignUpScreen checkLogoSignUpScreen() throws Exception {
        if (displayed(lifepoints_title) == false) {
            throw new Exception("The LifePoints Logo is not displayed on the Sign Up screen");
        }
        return this;
    }

    public SignUpScreen checkSignUpEmailError() throws Exception {
        checkErrorTranslation(signup_screen_email_error, "");
//        if (getSignUpEmailError().compareTo() != 0) {
//            throw new Exception("The email error message on the Sign Up screen do not match the translation file");
//        }
        return this;
    }


    public SignUpScreen checkSignUpScreenTranslations() throws Exception {
        WebElement texts[] = {signup_screen_email, signup_screen_title, signup_screen_text, signup_screen_signUp_button, signup_screen_signIn_button};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (signup_screen_email.getText().compareTo() != 0) {
//            throw new Exception("The email text of the Sign Up screen do not match the translation file");
//        }
//        clickElement(signup_screen_email);
//        if (signup_screen_emailAddress_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email placeholder of the Sign Up screen do not match the translation file");
//        }
//        if (signup_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the Sign Up screen do not match the translation file");
//        }
//        if (signup_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The text of the Sign Up screen do not match the translation file");
//        }
//        if (signup_screen_signUp_button.getText().compareTo() != 0) {
//            throw new Exception("The sign up button text of the Sign Up screen do not match the translation file");
//        }
//        if (signup_screen_signIn_button.getText().compareTo() != 0) {
//            throw new Exception("The sign in button text of the Sign Up screen do not match the translation file");
//        }
        return this;
    }

    public SignUpScreen checkSignUpScreenPlaceholderTranslations() throws Exception {
        checkPlaceholderTranslation(signup_screen_email, signup_screen_emailAddress_placeholder, " ");
        return this;
    }

}
