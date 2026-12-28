package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

public class ErrorPopupScreen extends BaseTest {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement popup_error;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement popup_error_text;

    @iOSXCUITFindBy(accessibility = "")
    WebElement popup_error_cancel_button;

    @AndroidFindBy(id = "")
    WebElement popup_error_ok_button;

    @AndroidFindBy(id = "")
    WebElement popup_error_contactUs_button;

    public boolean checkPopupDisplayed(){
        if(displayed(popup_error) == false){
            return false;
        }
        else {
            return true;
        }
    }

    public HelpCenterScreen contactUs(){
        clickElement(popup_error_contactUs_button);
        return new HelpCenterScreen();
    }

    public void clickOk(){
        clickElement(popup_error_ok_button);
    }

    public void clickCancel(){
        clickElement(popup_error_cancel_button);
    }



    public ErrorPopupScreen checkPopupErrorTextTranslation() throws Exception{
        checkTranslation(popup_error_text, " ");
//        if (popup_error_text.getText().compareTo() != 0) {
//            throw new Exception("The error popup text do not match the translation file");
//        }
        return this;
    }

    public ErrorPopupScreen checkPopupErrorCancelButtonTranslation() throws Exception{
        checkTranslation(popup_error_cancel_button, " ");
//        if (popup_error_cancel_button.getText().compareTo() != 0) {
//            throw new Exception("The error popup cancel button text do not match the translation file");
//        }
        return this;
    }

    public ErrorPopupScreen checkPopupErrorContactUsButtonTranslation() throws Exception{
        checkTranslation(popup_error_contactUs_button, " ");
//        if (popup_error_contactUs_button.getText().compareTo() != 0) {
//            throw new Exception("The error popup contact us button text do not match the translation file");
//        }
        return this;
    }

}
