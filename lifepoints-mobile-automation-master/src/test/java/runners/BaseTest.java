package runners;

import com.qa.utils.TestUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.remote.IOSMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import org.apache.commons.io.input.WindowsLineEndingInputStream;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected static AppiumDriver driver ;
    protected static Properties properties;

    public BaseTest(){
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        //PageFactory.initElements(driver, this);
    }

    public static AppiumDriver initializeDriver(String platformName) throws Exception { // (String platformVersion, String udid, String deviceName)

        switch (platformName) {
            case "Android":
                DesiredCapabilities androidCaps = new DesiredCapabilities();
                androidCaps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
                androidCaps.setCapability(MobileCapabilityType.DEVICE_NAME, "Pixel 3");
                androidCaps.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
                androidCaps.setCapability(MobileCapabilityType.UDID, "RF8T3003G3N");
                androidCaps.setCapability("newCommandTimeout", 300);
                //String appPath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "app/com.kantarprofiles.lifepoints-v1.2.6(144)-prod-debug.apk";
                //androidCaps.setCapability(MobileCapabilityType.APP, appPath); // OR appActivity (only if no need to login, OR :
                //androidCaps.setCapability("appPackage", "com.kantarprofiles.lifepoints"); // CLI command: adb shell dumpsys window | grep -E mCurrentFocus
                androidCaps.setCapability("appActivity","com.kantarprofiles.lifepoints.ui.activity.SplashScreenActivity");
                // URL url_Android = new URL("http://0.0.0.0:4724/wd/hub");
                URL url_Android = new URL("http://0.0.0.0:4723");
                return new AndroidDriver(url_Android, androidCaps); // AppiumDriver androidDriver = new AndroidDriver(url_Android, androidCaps);

            case "iOS":
                DesiredCapabilities iOSCaps = new DesiredCapabilities();
                iOSCaps.setCapability(MobileCapabilityType.PLATFORM_NAME, "IOS");
                iOSCaps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "16.2");
                iOSCaps.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone de Maria");
                iOSCaps.setCapability(MobileCapabilityType.AUTOMATION_NAME, "XCUITest");
                iOSCaps.setCapability(MobileCapabilityType.UDID, "00008101-000235E23C06001E");
                iOSCaps.setCapability(IOSMobileCapabilityType.XCODE_ORG_ID, "H452J9G423");
                iOSCaps.setCapability(MobileCapabilityType.NO_RESET, true);
                iOSCaps.setCapability(IOSMobileCapabilityType.XCODE_SIGNING_ID, "iPhone Developer");
                iOSCaps.setCapability("newCommandTimeout", 300);
                iOSCaps.setCapability(IOSMobileCapabilityType.BUNDLE_ID, "com.lightspeed.lifepointsv2-stable"); // com.lightspeed.lifepointsv2
                iOSCaps.setCapability(IOSMobileCapabilityType.USE_NEW_WDA, true);
                // String appPath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "app" +  File.separator + "iOS.RealDevice.SauceLabs.Mobile.Sample.app.2.7.1.ipa" ;
                //caps.setCapability(MobileCapabilityType.APP, appPath);
                //caps.setCapability("appPackage", "com.kantarprofiles.lifepoints-v2");
                URL url_iOS = new URL("http://0.0.0.0:4723"); // URL url = new URL("http://0.0.0.0:4723/wd/hub");
                return new IOSDriver(url_iOS, iOSCaps); // AppiumDriver iOSdriver = new IOSDriver(url_iOS, iOSCaps);

            default:
                throw new Exception("Invalid Platform");
        }
    }

    public static void waitForElementToAppear(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(TestUtils.WAIT));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementToBeSelected(WebElement element){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(10));
        wait.until(ExpectedConditions.elementToBeSelected(element));
    }

    public static void clickElement(WebElement element){
        waitForElementToAppear(element);
        element.click();
    }

    public static void emptyField(WebElement element){
        waitForElementToAppear(element);
        element.clear();
    }

    public static void enterText(WebElement element, String text){
        emptyField(element);
        clickElement(element);
        element.sendKeys(text);
    }

    public static void selected(WebElement element){
        waitForElementToAppear(element);
        element.isSelected();
    }

    public static boolean enabled(WebElement element){
        waitForElementToAppear(element);
        return element.isEnabled();
    }

    public static void getAttribute(WebElement element, String attribute){
        waitForElementToAppear(element);
        element.getAttribute(attribute);
    }

    public static void getText(WebElement element){
        waitForElementToAppear(element);
        if(driver.getCapabilities().getPlatformName().toString().compareTo("iOS") == 0){
            getAttribute(element,"label");
        }
        else {
            getAttribute(element,"text");
        }
    }

    public static void checkTranslation(WebElement element, String text) throws Exception {
        waitForElementToAppear(element);
        if (element.getText().compareTo(text) != 0) {
            throw new Exception("The text do not match the translation file");
        }
    }

    public static void showPlaceholder(WebElement element) {
        clickElement(element);
    }

    public static void checkPlaceholderTranslation(WebElement field, WebElement element, String text) throws Exception {
        showPlaceholder(field);
        if (element.getText().compareTo(text) != 0) {
            throw new Exception("The placeholder do not match the translation file");
        }
    }

    public static void checkErrorTranslation(WebElement element, String text) throws Exception {
        if (element.getText().compareTo(text) != 0) {
            throw new Exception("The error do not match the translation file");
        }
    }

    public static boolean displayed(WebElement element){
        waitForElementToAppear(element);
        return element.isDisplayed();
    }

    public static void scrollToSee(WebElement element){
        waitForElementToAppear(element);

    }

    public static void swipeToSee(WebElement element){
        waitForElementToAppear(element);

    }

    public void quitDriver(){
        driver.quit();
    }

}
