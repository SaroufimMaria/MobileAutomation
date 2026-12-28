package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.testng.internal.EclipseInterface;
import runners.BaseTest;

import java.util.Random;

import static java.lang.Integer.parseInt;

public class CancelAccountScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_logo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_points;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_cancelAccount_button;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_popup_back_button;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_x_button;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_logo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_title;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_note;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_description;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option1_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option1_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option2_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option2_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option3_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option3_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option4_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option4_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option5_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option5_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option6_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option6_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option7_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option7_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option8_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option8_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option9_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option9_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option10_text;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_option10_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_other;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_other_checkbox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_textBox;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_textBox_counter;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement cancelAccount_screen_submit_button;

//    // To be deleted when the new flow is live:
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "")
//    WebElement cancelAccount_oldPopup_backButton;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "")
//    WebElement cancelAccount_oldPopup_title;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "")
//    WebElement cancelAccount_oldPopup_text;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "")
//    WebElement cancelAccount_oldPopup_proceedButton;

    public boolean isUnsubscribePopupDisplayed() {
        if (displayed(cancelAccount_popup_title) == true) {
            return true;
        } else {
            return false;
        }
    }

    public CancelAccountScreen checkUnsubscribePopupLogo() throws Exception {
        if (displayed(cancelAccount_popup_logo) == false) {
            throw new Exception("The logo is not displayed on the unsubscribe popup");
        }
        return this;
    }

    public CancelAccountScreen cancelNow() {
        clickElement(cancelAccount_popup_cancelAccount_button);
        return this;
    }

    public MyProfileScreen doNotUnsubscribe() {
        clickElement(cancelAccount_popup_back_button);
        return new MyProfileScreen();
    }

    public String checkPointsDisplayed() {
        return cancelAccount_popup_points.getText();
    }

    public CancelAccountScreen checkUnsubscribePopupTranslations() throws Exception {
        WebElement texts[] = {cancelAccount_popup_title, cancelAccount_popup_text, cancelAccount_popup_cancelAccount_button, cancelAccount_popup_back_button};
        String trans[] = {" ", " ", " ", " "};

        for(int i = 0 ; i < texts.length; i++){
            checkTranslation(texts[i], trans[i]);
        }
//        if (cancelAccount_popup_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the unsubscribe popup do not match the translation file");
//        }
//        if (cancelAccount_popup_text.getText().compareTo() != 0) {
//            throw new Exception("The text on the unsubscribe popup do not match the translation file");
//        }
//        if (cancelAccount_popup_cancelAccount_button.getText().compareTo() != 0) {
//            throw new Exception("The cancel account button text on the unsubscribe popup do not match the translation file");
//        }
//        if (cancelAccount_popup_back_button.getText().compareTo() != 0) {
//            throw new Exception("The back button text on the unsubscribe popup do not match the translation file");
//        }
        return this;
    }

    public CancelAccountScreen isHelpUsImprovePopupDisplayed() throws Exception {
        if (displayed(cancelAccount_screen_title) == false) {
            throw new Exception("The Help Us Improve screen did not open after unsubscribing");
        }
        return this;
    }

    public SignInScreen closeHelpUsImprove() {
        clickElement(cancelAccount_screen_x_button);
        return new SignInScreen();
    }

    public SignInScreen submitHelpUsImprove() {
        clickElement(cancelAccount_screen_submit_button);
        return new SignInScreen();
    }

    public boolean checkSubmitStateOnHelpUsImprove() {
        if (cancelAccount_screen_submit_button.isEnabled()) {
            return true;
        } else {
            return false;
        }
    }

    public CancelAccountScreen uncheckCheckedOption() throws Exception {
        if (cancelAccount_screen_option1_checkbox.isEnabled()) {
            clickElement(cancelAccount_screen_option1_checkbox);
            if (cancelAccount_screen_option1_checkbox.isEnabled()) {
                throw new Exception("The option is not unchecked when I click on it");
            }
        }
        return this;
    }

    public CancelAccountScreen checkUncheckedOption() throws Exception {
        if (cancelAccount_screen_option1_checkbox.isEnabled() == false) {
            clickElement(cancelAccount_screen_option1_checkbox);
            if (cancelAccount_screen_option1_checkbox.isEnabled() == false) {
                throw new Exception("The option is not checked when I click on it");
            }
        }
        return this;
    }

    public CancelAccountScreen selectOptionHelUsImproveScreen() {
        WebElement helpUsImproveOptions1[] = new WebElement[]{cancelAccount_screen_option1_checkbox, cancelAccount_screen_option2_checkbox, cancelAccount_screen_option3_checkbox};
        WebElement helpUsImproveOptions2[] = new WebElement[]{cancelAccount_screen_option4_checkbox, cancelAccount_screen_option5_checkbox, cancelAccount_screen_option6_checkbox};
        WebElement helpUsImproveOptions3[] = new WebElement[]{cancelAccount_screen_option7_checkbox, cancelAccount_screen_option8_checkbox, cancelAccount_screen_option9_checkbox};
        Random randomIndex = new Random();
        clickElement(helpUsImproveOptions1[randomIndex.nextInt(3)]);
        clickElement(helpUsImproveOptions2[randomIndex.nextInt(3)]);
        clickElement(helpUsImproveOptions3[randomIndex.nextInt(3)]);
        return this;
    }

    public CancelAccountScreen selectOtherOption() {
        clickElement(cancelAccount_screen_other_checkbox);
        return this;
    }

    public boolean checkTextBoxDisplay() {
        if (displayed(cancelAccount_screen_textBox)) {
            return true;
        } else {
            return false;
        }
    }

    public CancelAccountScreen openTextBox() {
        if(checkTextBoxDisplay() == false){
            clickElement(cancelAccount_screen_other_checkbox);
        }
        return this;
    }

    public CancelAccountScreen enterMoreThanThousandCharacters() throws Exception{
        openTextBox();
        String test = "This is a forty characters text phrase !";
        for(int i = 0; i < 25; i++){
            enterText(cancelAccount_screen_textBox, test);
        }
        enterText(cancelAccount_screen_textBox, "a");
        int counter = cancelAccount_screen_textBox.getText().length();
        if(counter > 1000 ){
            throw new Exception("I could enter more than 1000 characters in the text box of the Help Us Improve screen");
        }
        return this;
    }

    public CancelAccountScreen checkCharactersCounter() throws Exception {
        openTextBox();
        cancelAccount_screen_textBox.clear();
        int expectedCounter = 1000;
        for(int i = 0; i < 10; i++){
            enterText(cancelAccount_screen_textBox, "a");
            expectedCounter = expectedCounter - 1;
            int actualCounter = parseInt(cancelAccount_screen_textBox_counter.getText() , 10);
            if(expectedCounter != actualCounter){
                throw new Exception("The counter is not giving the true value");
            }
        }
        return this;
    }

    public CancelAccountScreen checkHelpUsImproveTranslation() throws Exception{

        WebElement texts[] = {cancelAccount_screen_note, cancelAccount_screen_title, cancelAccount_screen_description, cancelAccount_screen_option1_text,
                cancelAccount_screen_option2_text, cancelAccount_screen_option3_text, cancelAccount_screen_option4_text, cancelAccount_screen_option5_text,
                cancelAccount_screen_option6_text, cancelAccount_screen_option7_text, cancelAccount_screen_option8_text, cancelAccount_screen_option9_text,
                cancelAccount_screen_option10_text, cancelAccount_screen_other, cancelAccount_screen_submit_button};
        String trans[] = {" ", " ", " ", " "};

        for(int i = 0 ; i < texts.length; i++){
            checkTranslation(texts[i], trans[i]);
        }
//        if (cancelAccount_screen_note.getText().compareTo() != 0) {
//            throw new Exception("The note on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_title.getText().compareTo() != 0) {
//            throw new Exception("The title on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_description.getText().compareTo() != 0) {
//            throw new Exception("The description on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option1_text.getText().compareTo() != 0) {
//            throw new Exception("The 1st option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option2_text.getText().compareTo() != 0) {
//            throw new Exception("The 2nd option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option3_text.getText().compareTo() != 0) {
//            throw new Exception("The 3rd option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option4_text.getText().compareTo() != 0) {
//            throw new Exception("The 4th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option5_text.getText().compareTo() != 0) {
//            throw new Exception("The 5th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option6_text.getText().compareTo() != 0) {
//            throw new Exception("The 6th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option7_text.getText().compareTo() != 0) {
//            throw new Exception("The 7th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option8_text.getText().compareTo() != 0) {
//            throw new Exception("The 8th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option9_text.getText().compareTo() != 0) {
//            throw new Exception("The 9th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_option10_text.getText().compareTo() != 0) {
//            throw new Exception("The 10th option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_other.getText().compareTo() != 0) {
//            throw new Exception("The other option on the unsubscribe screen do not match the translation file");
//        }
//        if (cancelAccount_screen_submit_button.getText().compareTo() != 0) {
//            throw new Exception("The submit button text on the unsubscribe screen do not match the translation file");
//        }
        return this;
    }

}
