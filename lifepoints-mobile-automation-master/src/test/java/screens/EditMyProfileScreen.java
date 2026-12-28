package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import runners.BaseTest;

import java.util.Random;

public class EditMyProfileScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_backButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_saveButton;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_surnameTextField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_sexDropdown;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_genderDropDown;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address1TextField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address2TextField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_cityTextField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_stateDropdown;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_postcodeTextField;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_surnameTextField_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_sexDropdown_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_genderDropDown_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address1TextField_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address2TextField_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_cityTextField_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_stateDropdown_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_postcodeTextField_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_sexDropDown_option;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_genderDropDown_option;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_stateDropDown_option;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_surnameTextField_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address1TextField_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_address2TextField_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_cityTextField_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_postcodeTextField_placeholder;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_success_popup;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_success_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_success_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement editMyInfo_screen_success_popup_button;

    public boolean isEditProfileScreenOpen() {
        if (displayed(editMyInfo_screen_saveButton) == false) {
            return false;
        } else {
            return true;
        }
    }

    public MyProfileScreen clickSave() {
        clickElement(editMyInfo_screen_saveButton);
        return new MyProfileScreen();
    }

    public MyProfileScreen clickBack() {
        clickElement(editMyInfo_screen_backButton);
        return new MyProfileScreen();
    }

    public EditMyProfileScreen editSurname(String surname) {
        editMyInfo_screen_surnameTextField.clear();
        enterText(editMyInfo_screen_surnameTextField, surname);
        return this;
    }

    public EditMyProfileScreen editAddress1(String add1) {
        editMyInfo_screen_address1TextField.clear();
        enterText(editMyInfo_screen_address1TextField, add1);
        return this;
    }

    public EditMyProfileScreen editAddress2(String add2) {
        editMyInfo_screen_address2TextField.clear();
        enterText(editMyInfo_screen_address2TextField, add2);
        return this;
    }

    public EditMyProfileScreen editCity(String city) {
        editMyInfo_screen_cityTextField.clear();
        enterText(editMyInfo_screen_cityTextField, city);
        return this;
    }

    public EditMyProfileScreen editPostcode(String postcode) {
        editMyInfo_screen_postcodeTextField.clear();
        enterText(editMyInfo_screen_postcodeTextField, postcode);
        return this;
    }

    public EditMyProfileScreen editSexSelection() {
        openSexDropDown();
        Select state = new Select(editMyInfo_screen_sexDropDown_option);
        Random random = new Random();
        state.selectByIndex(random.nextInt(2));
        return this;
    }

    public EditMyProfileScreen openSexDropDown() {
        if (checkSexDropDown() == false) {
            clickElement(editMyInfo_screen_sexDropdown);
        }
        return this;
    }

    public boolean checkSexDropDown() {
        if (displayed(editMyInfo_screen_sexDropdown) == false) {
            return false;
        } else {
            return true;
        }
    }

    public EditMyProfileScreen editGenderSelection() {
        openGenderDropDown();
        Select state = new Select(editMyInfo_screen_genderDropDown_option);
        Random random = new Random();
        state.selectByIndex(random.nextInt(4));
        return this;
    }

    public EditMyProfileScreen openGenderDropDown() {
        if (checkGenderDropDown() == false) {
            clickElement(editMyInfo_screen_genderDropDown);
        }
        return this;
    }

    public boolean checkGenderDropDown() {
        if (displayed(editMyInfo_screen_genderDropDown) == false) {
            return false;
        } else {
            return true;
        }
    }

    public EditMyProfileScreen editStateSelection() {
        openStateDropDown();
        Select state = new Select(editMyInfo_screen_stateDropDown_option);
        Random random = new Random();
        state.selectByIndex(random.nextInt(2));
        return this;
    }

    public EditMyProfileScreen openStateDropDown() {
        if (checkStateDropDown() == false) {
            clickElement(editMyInfo_screen_stateDropdown);
        }
        return this;
    }

    public boolean checkStateDropDown() {
        if (displayed(editMyInfo_screen_stateDropdown) == false) {
            return false;
        } else {
            return true;
        }
    }

    public EditMyProfileScreen checkEditMyProfileErrorsTranslation() throws Exception {
        WebElement texts[] = {editMyInfo_screen_surnameTextField_error, editMyInfo_screen_sexDropdown_error, editMyInfo_screen_genderDropDown_error,
                editMyInfo_screen_address1TextField_error, editMyInfo_screen_address2TextField_error, editMyInfo_screen_cityTextField_error,
                editMyInfo_screen_stateDropdown_error, editMyInfo_screen_postcodeTextField_error};
        String trans[] = {" ", " ", " ", " ", " ", " ", " ", " "};
        clickElement(editMyInfo_screen_saveButton);
        for (int i = 0; i < texts.length; i++) {
            checkErrorTranslation(texts[i], trans[i]);
        }
        return this;
    }

//    public void checkSurnameError() throws Exception{
//        if(editMyInfo_screen_surnameTextField_error.getText().compareTo() != 0 ){
//            throw new Exception("The last name/surname error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkSexError() throws Exception{
//        if(editMyInfo_screen_sexDropdown_error.getText().compareTo() != 0 ){
//            throw new Exception("The Sex error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkGenderError() throws Exception{
//        if(editMyInfo_screen_genderDropDown_error.getText().compareTo() != 0 ){
//            throw new Exception("The gender error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkAddress1Error() throws Exception{
//        if(editMyInfo_screen_address1TextField_error.getText().compareTo() != 0 ){
//            throw new Exception("The address line 1 error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkAddress2Error() throws Exception{
//        if(editMyInfo_screen_address2TextField_error.getText().compareTo() != 0 ){
//            throw new Exception("The address line 2 error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkCityError() throws Exception{
//        if(editMyInfo_screen_cityTextField_error.getText().compareTo() != 0 ){
//            throw new Exception("The city error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkStateError() throws Exception{
//        if(editMyInfo_screen_stateDropdown_error.getText().compareTo() != 0 ){
//            throw new Exception("The state/province error displayed in the edit my profile screen do not match translation file");
//        }
//    }

//    public void checkPostcodeError() throws Exception{
//        if(editMyInfo_screen_postcodeTextField_error.getText().compareTo() != 0 ){
//            throw new Exception("The postcode error displayed in the edit my profile screen do not match translation file");
//        }
//    }

    public EditMyProfileScreen checkEditMyInformationScreenTranslation() throws Exception {
        WebElement texts[] = {editMyInfo_screen_title, editMyInfo_screen_surnameTextField, editMyInfo_screen_address1TextField, editMyInfo_screen_address2TextField,
                editMyInfo_screen_cityTextField, editMyInfo_screen_postcodeTextField, editMyInfo_screen_sexDropdown, editMyInfo_screen_genderDropDown,
                editMyInfo_screen_stateDropdown};
        String trans[] = {" ", " "};
        for (int i = 0; i < texts.length; i++) {
            checkTranslation(texts[i], trans[i]);
        }
//        if (editMyInfo_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_surnameTextField.getText().compareTo() != 0) {
//            throw new Exception("The surname/last name text in the edit my profile screen do not match translation file");
//        }
//        clickElement(editMyInfo_screen_surnameTextField);
//        if (editMyInfo_screen_surnameTextField_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The surname/last name placeholder in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_address1TextField.getText().compareTo() != 0) {
//            throw new Exception("The address 1 text in the edit my profile screen do not match translation file");
//        }
//        clickElement(editMyInfo_screen_address1TextField);
//        if (editMyInfo_screen_address1TextField_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The address 1 placeholder in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_address2TextField.getText().compareTo() != 0) {
//            throw new Exception("The address 2 text in the edit my profile screen do not match translation file");
//        }
//        clickElement(editMyInfo_screen_address2TextField);
//        if (editMyInfo_screen_address2TextField_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The address 2 placeholder in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_cityTextField.getText().compareTo() != 0) {
//            throw new Exception("The city text in the edit my profile screen do not match translation file");
//        }
//        clickElement(editMyInfo_screen_cityTextField);
//        if (editMyInfo_screen_cityTextField_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The city placeholder in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_postcodeTextField.getText().compareTo() != 0) {
//            throw new Exception("The postcode text in the edit my profile screen do not match translation file");
//        }
//        clickElement(editMyInfo_screen_postcodeTextField);
//        if (editMyInfo_screen_postcodeTextField_placeholder.getText().compareTo() != 0) {
//            throw new Exception("The postcode placeholder in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_sexDropdown.getText().compareTo() != 0) {
//            throw new Exception("The sex dropdown text in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_genderDropDown.getText().compareTo() != 0) {
//            throw new Exception("The gender dropdown text in the edit my profile screen do not match translation file");
//        }
//        if (editMyInfo_screen_stateDropdown.getText().compareTo() != 0) {
//            throw new Exception("The state/province dropdown text in the edit my profile screen do not match translation file");
//        }
        return this;
    }

    public EditMyProfileScreen checkEditMyInformationScreenPlaceholderTranslation() throws Exception {
        WebElement field[] = {editMyInfo_screen_surnameTextField, editMyInfo_screen_address1TextField, editMyInfo_screen_address2TextField, editMyInfo_screen_cityTextField,
                editMyInfo_screen_postcodeTextField};
        WebElement texts[] = {editMyInfo_screen_surnameTextField_placeholder, editMyInfo_screen_address1TextField_placeholder, editMyInfo_screen_address2TextField_placeholder,
                editMyInfo_screen_cityTextField_placeholder, editMyInfo_screen_postcodeTextField_placeholder};
        String trans[] = {" ", " "};

        for (int i = 0; i < texts.length; i++) {
            checkPlaceholderTranslation(field[i], texts[i], trans[i]);
        }
        return this;
    }

}