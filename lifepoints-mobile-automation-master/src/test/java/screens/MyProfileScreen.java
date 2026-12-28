package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class MyProfileScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_editButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_nameDisplayed;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_emailDisplayed;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_sexDisplayed;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_dobDisplayed;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_personalInfo_addressesDisplayed;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_EmailAddress_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_password_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_EmailAddress_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_password_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_emailAddress_editButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section2_changePassword_editButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section3_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section3_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement myProfile_screen_section3_cancelNowButton;

    public MyProfileScreen isMyProfileScreenOpen() throws Exception {
        if (displayed(myProfile_screen_title) == false) {
            throw new Exception("The my profile screen did not open after clicking on the my profile hyperlink");
        }
        return this;
    }

    public EditMyProfileScreen goToEditMyProfile() {
        clickElement(myProfile_screen_personalInfo_editButton);
        return new EditMyProfileScreen();
    }

    public ChangeEmailScreen goToChangeEmailAddress() {
        clickElement(myProfile_screen_section2_emailAddress_editButton);
        return new ChangeEmailScreen();
    }

    public ChangePasswordScreen goToChangePassword() {
        clickElement(myProfile_screen_section2_changePassword_editButton);
        return new ChangePasswordScreen();
    }

    public CancelAccountScreen cancelAccount() {
        clickElement(myProfile_screen_section3_cancelNowButton);
        return new CancelAccountScreen();
    }

    public MyProfileScreen checkNameDisplayed(String enteredName) throws Exception {
        if (myProfile_screen_personalInfo_nameDisplayed.getText().compareTo(enteredName) != 0) {
            throw new Exception("The displayed name in the my profile section do not match the actual user's name");
        }
        return this;
    }

    public MyProfileScreen checkEmailDisplayed(String enteredEmail) throws Exception {
        if (myProfile_screen_personalInfo_emailDisplayed.getText().compareTo(enteredEmail) != 0) {
            throw new Exception("The displayed email in the my profile section do not match the actual user's email address");
        }
        return this;
    }

    public MyProfileScreen checkSexDisplayed(String chosenSex) throws Exception {
        if (myProfile_screen_personalInfo_sexDisplayed.getText().compareTo(chosenSex) != 0) {
            throw new Exception("The displayed sex in the my profile section do not match the actual user's chosen sex");
        }
        return this;
    }

    public MyProfileScreen checkDOBDisplayed(String addedDOB) throws Exception {
        if (myProfile_screen_personalInfo_dobDisplayed.getText().compareTo(addedDOB) != 0) {
            throw new Exception("The displayed date of birth in the my profile section do not match the actual user's date of birth");
        }
        return this;
    }

    public MyProfileScreen checkAddressesDisplayed(String enteredAddresses) throws Exception {
        if (myProfile_screen_personalInfo_addressesDisplayed.getText().compareTo(enteredAddresses) != 0) {
            throw new Exception("The displayed addresses in the my profile section do not match the actual user's address");
        }
        return this;
    }

    public MyProfileScreen checkMyProfileScreenTranslations() throws Exception {
        WebElement texts[] = {myProfile_screen_title, myProfile_screen_section2_title, myProfile_screen_section3_title, myProfile_screen_section3_cancelNowButton,
                myProfile_screen_section2_EmailAddress_title, myProfile_screen_section2_password_title, myProfile_screen_section2_EmailAddress_text,
                myProfile_screen_section2_password_text, myProfile_screen_section3_text};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (myProfile_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the My Profile screen do not match the translation file");
//        }
//        if (myProfile_screen_section2_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the My Profile - section 2 screen do not match the translation file");
//        }
//        if (myProfile_screen_section3_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the My Profile - section 3 screen do not match the translation file");
//        }
//        if (myProfile_screen_section3_cancelNowButton.getText().compareTo() != 0) {
//            throw new Exception("The cancel account text button of the My Profile screen do not match the translation file");
//        }
//        if (myProfile_screen_section2_EmailAddress_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the Email Address section on the My Profile screen do not match the translation file");
//        }
//        if (myProfile_screen_section2_password_title.getText().compareTo() != 0) {
//            throw new Exception("The title of the Password section on the My Profile screen do not match the translation file");
//        }
//        if (myProfile_screen_section2_EmailAddress_text.getText().compareTo() != 0) {
//            throw new Exception("The text of the Email Address section on the My Profile screen do not match the translation file");
//        }
//        if (myProfile_screen_section2_password_text.getText().compareTo() != 0) {
//            throw new Exception("The text of the Password section on the My Profile screen do not match the translation file");
//        }
//        if (.getText().compareTo() != 0) {
//            throw new Exception("The text of the Cancel Account section on the My Profile screen do not match the translation file");
//        }
        return this;
    }

}
