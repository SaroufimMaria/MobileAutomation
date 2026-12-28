package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class ChangePasswordScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_saveButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_backButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_description;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_currentPassword_textField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_newPassword_textField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_confirmPassword_textField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_currentPassword_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_newPassword_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_confirmPassword_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_currentPassword_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_newPassword_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_confirmPassword_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_success_popup;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_success_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement changePassword_screen_success_popup_text;

    public ChangePasswordScreen isChangePasswordScreenOpen() throws Exception {
        if (displayed(changePassword_screen_title) == false) {
            throw new Exception("The change password screen did not open after clicking on its edit icon");
        }
        return this;
    }

    public ChangePasswordScreen enterCurrentPassword(String currentPassword) {
        enterText(changePassword_screen_currentPassword_textField, currentPassword);
        return this;
    }

    public ChangePasswordScreen enterNewPassword(String newPassword) {
        enterText(changePassword_screen_newPassword_textField, newPassword);
        return this;
    }

    public ChangePasswordScreen confirmNewPassword(String confirmPassword) {
        enterText(changePassword_screen_confirmPassword_textField, confirmPassword);
        return this;
    }

    public ChangePasswordScreen saveChangedPassword() {
        clickElement(changePassword_screen_saveButton);
        return this;
    }

    public ChangePasswordScreen isPasswordChangedSuccessPopupDisplayed() throws Exception {
        if (displayed(changePassword_screen_success_popup) == false) {
            throw new Exception("The success popup did not appear after saving the change password");
        }
        return this;
    }

    public MyProfileScreen closeChangePasswordScreen() {
        clickElement(changePassword_screen_backButton);
        return new MyProfileScreen();
    }

    public ChangePasswordScreen checkChangePasswordErrorsTranslations() throws Exception {
        WebElement texts[] = {changePassword_screen_currentPassword_error, changePassword_screen_newPassword_error, changePassword_screen_confirmPassword_error};
        String trans[] = {" ", " ", " "};
        clickElement(changePassword_screen_saveButton);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

    public ChangePasswordScreen checkChangePasswordScreenTranslations() throws Exception {
        WebElement texts[] = {changePassword_screen_title, changePassword_screen_text, changePassword_screen_description, changePassword_screen_currentPassword_textField,
                changePassword_screen_newPassword_textField, changePassword_screen_confirmPassword_textField};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (changePassword_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The first description on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_description.getText().compareTo() != 0) {
//            throw new Exception("The second description on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_currentPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The current password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_currentPassword_textField);
//        if (changePassword_screen_currentPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The current password placeholder of the change email screen do not match the translation file");
//        }
//        if (changePassword_screen_newPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The new password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_newPassword_textField);
//        if (changePassword_screen_newPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The new password placeholder of the change email screen do not match the translation file");
//        }
//        if (changePassword_screen_confirmPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The confirmed password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_confirmPassword_textField);
//        if (changePassword_screen_confirmPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The confirmed password placeholder of the change email screen do not match the translation file");
//        }
        return this;
    }

    public ChangePasswordScreen checkChangePasswordScreenPlaceholdersTranslations() throws Exception {
        WebElement field[] = {changePassword_screen_currentPassword_textField, changePassword_screen_newPassword_textField, changePassword_screen_confirmPassword_textField};
        WebElement texts[] = {changePassword_screen_currentPassword_placeholder, changePassword_screen_newPassword_placeholder, changePassword_screen_confirmPassword_placeholder};
        String trans[] = {" ", " ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
//        if (changePassword_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_text.getText().compareTo() != 0) {
//            throw new Exception("The first description on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_description.getText().compareTo() != 0) {
//            throw new Exception("The second description on the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_currentPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The current password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_currentPassword_textField);
//        if (changePassword_screen_currentPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The current password placeholder of the change email screen do not match the translation file");
//        }
//        if (changePassword_screen_newPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The new password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_newPassword_textField);
//        if (changePassword_screen_newPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The new password placeholder of the change email screen do not match the translation file");
//        }
//        if (changePassword_screen_confirmPassword_textField.getText().compareTo() != 0) {
//            throw new Exception("The confirmed password text field on the change email screen do not match the translation file");
//        }
//        clickElement(changePassword_screen_confirmPassword_textField);
//        if (changePassword_screen_confirmPassword_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The confirmed password placeholder of the change email screen do not match the translation file");
//        }
        return this;
    }

    public ChangePasswordScreen checkChangePasswordPopupTranslations() throws Exception {
        WebElement texts[] = {changePassword_screen_success_popup_title, changePassword_screen_success_popup_text};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (changePassword_screen_success_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the Success popup of the change password screen do not match the translation file");
//        }
//        if (changePassword_screen_success_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The description on the Success popup of the change password screen do not match the translation file");
//        }
        return this;
    }

}
