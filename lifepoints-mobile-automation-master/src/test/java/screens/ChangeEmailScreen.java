package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class ChangeEmailScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_saveButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_backButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_currentPassword_textField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_newEmailAddress_textField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_currentPassword_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_newEmailAddress_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_currentPassword_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_newEmailAddress_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_allSet_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_allSet_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changeEmail_screen_allSet_popup_okButton;

    public ChangeEmailScreen isChangeEmailScreenOpen() throws Exception {
        if (displayed(changeEmail_screen_title) == false) {
            throw new Exception("The change email screen did not open after clicking on its edit icon");
        }
        return this;
    }

    public ChangeEmailScreen enterCurrentPassword(String currentPassword) {
        enterText(changeEmail_screen_currentPassword_textField, currentPassword);
        return this;
    }

    public ChangeEmailScreen enterNewEmailAddress(String newEmailAddress) {
        enterText(changeEmail_screen_newEmailAddress_textField, newEmailAddress);
        return this;
    }

    public ChangeEmailScreen saveChangedEmailAddress() {
        clickElement(changeEmail_screen_saveButton);
        return this;
    }

    public ChangeEmailScreen isChangeEmailAllSetPopupDisplayed() throws Exception {
        if (displayed(changeEmail_screen_allSet_popup_title) == false) {
            throw new Exception("The all set popup window did not appear after saving the new email address on the Change Email screen");
        }
        return this;
    }

    public MyProfileScreen closeChangeEmailAddressScreen() {
        clickElement(changeEmail_screen_backButton);
        return new MyProfileScreen();
    }

    public MyProfileScreen closeChangeEmailAddressAllSetPopup() {
        clickElement(changeEmail_screen_allSet_popup_okButton);
        return new MyProfileScreen();
    }

    public ChangeEmailScreen checkSignInScreenErrorsTranslations() throws Exception {
        WebElement texts[] = {changeEmail_screen_currentPassword_error, changeEmail_screen_newEmailAddress_error};
        String trans[] = {" ", " ", " ", " "};
        clickElement(changeEmail_screen_saveButton);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
//        if(getChangeEmailPasswordError().compareTo() != 0){
//            throw new Exception("The password error message on the change email screen do not match the translation file");
//        }
//        if (getChangeEmailEmailError().compareTo() != 0) {
//            throw new Exception("The email address error message on the change email screen do not match the translation file");
//        }
        return this;
    }

    public ChangeEmailScreen checkChangeEmailScreenTranslations() throws Exception {
        WebElement texts[] = {changeEmail_screen_title, changeEmail_screen_text, changeEmail_screen_currentPassword_textField, changeEmail_screen_newEmailAddress_textField};
        String trans[] = {" ", " ", " ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (changeEmail_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_currentPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The current password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changeEmail_screen_currentPassword_textField);
//        if (changeEmail_screen_currentPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The current password placeholder of the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_newEmailAddress_textField.getText().compareTo() != 0) {
//            throw new Exception("The email address text field on the change email screen do not match the translation file");
//        }
//        clickElement(changeEmail_screen_newEmailAddress_textField);
//        if (changeEmail_screen_newEmailAddress_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email address placeholder of the change email screen do not match the translation file");
//        }
        return this;
    }

    public ChangeEmailScreen checkChangeEmailScreenPlaceholdersTranslations() throws Exception {
        WebElement field[] = {changeEmail_screen_newEmailAddress_textField, changeEmail_screen_currentPassword_textField};
        WebElement texts[] = {changeEmail_screen_currentPassword_placeholder, changeEmail_screen_newEmailAddress_placeholder};
        String trans[] = {" ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
//        if (changeEmail_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_currentPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The current password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changeEmail_screen_currentPassword_textField);
//        if (changeEmail_screen_currentPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The current password placeholder of the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_newEmailAddress_textField.getText().compareTo() != 0) {
//            throw new Exception("The email address text field on the change email screen do not match the translation file");
//        }
//        clickElement(changeEmail_screen_newEmailAddress_textField);
//        if (changeEmail_screen_newEmailAddress_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The email address placeholder of the change email screen do not match the translation file");
//        }
        return this;
    }

    public ChangeEmailScreen checkChangeEmailPopupTranslations() throws Exception {
        WebElement texts[] = {changeEmail_screen_allSet_popup_title, changeEmail_screen_allSet_popup_text};
        String trans[] = {" ", " ", " ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (changeEmail_screen_allSet_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the All Set popup of the change email screen do not match the translation file");
//        }
//        if (changeEmail_screen_allSet_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the All Set popup of the change email screen do not match the translation file");
//        }
        return this;
    }

}

