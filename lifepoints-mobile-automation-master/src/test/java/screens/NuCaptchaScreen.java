package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class NuCaptchaScreen {

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement nuCaptcha_characters;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement nuCaptcha_refresh;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement nuCaptcha_audio_challenge;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement nuCaptcha_description;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement nuCaptcha_text_field;

}
