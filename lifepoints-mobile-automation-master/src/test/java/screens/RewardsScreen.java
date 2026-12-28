package screens;

//import MainFiles.Managers.ScreenObjectManager;
//import MainFiles.FileReaders.ReadXML;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.touch.TouchActions;
import java.util.concurrent.TimeUnit;
//
//import static org.junit.Assert.assertEquals;

public class RewardsScreen {

    // ReadXML readXML = new ReadXML();

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "earnings_text")
    WebElement current_earnings_title;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_item_points")
    WebElement rewards_lps_balance;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_redeem_button")
    WebElement rewards_redeem_button;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "")
    WebElement rewards_browse_rewards_description;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "resolution_text")
    WebElement browse_rewards_hyperlink;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "history_text")
    WebElement your_history_title;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_allActivity_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_surveys_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_redeemed_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_oldestDate_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "text1")
    WebElement activity_history_newestDate_filter;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_item_text")
    WebElement activity_history_item;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_item_points")
    WebElement activity_history_item_lps;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_item_date")
    WebElement activity_history_item_date;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "activity_item_time")
    WebElement activity_history_item_time;

    @iOSXCUITFindBy(id = "")
    @AndroidFindBy(id = "back_to_top")
    WebElement rewards_arrow;

//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"LifePoints\"]/android.widget.TextView")
//    WebElement rewards_item_details;
//
//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Which of the following categories best describes your question?']/android.widget.TextView[2]")
//    WebElement rewards_points_dropdown;
//
//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(id = "request_subject")
//    WebElement rewards_subject_textbox;
//
//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Which of the following categories best describes your question?*\"]")
//    WebElement rewards_categories_dropdown;
//
//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(id = "request_description")
//    WebElement rewards_description_textbox;
//
//    @iOSXCUITFindBy(id = "")
//    @AndroidFindBy(id = "request-attachments")
//    WebElement rewards_add_file;

}

//    //    @iOSXCUITFindBy(id = "browse_rewards_button")
////    @AndroidFindBy(id = "browse_rewards_button")
////    MobileElement rewards_button;
//
////    @iOSXCUITFindBy(id = "activity_redeem_button")
////    @AndroidFindBy(id = "activity_redeem_button")
////    MobileElement activity_redeem_button;
//
////  @iOSXCUITFindBy(id = "activity_redeem_title")
////    @AndroidFindBy(id = "activity_redeem_title")
////    MobileElement activity_redeem_title;
////
////    @iOSXCUITFindBy(id = "activity_resolution_card")
////    @AndroidFindBy(id = "activity_resolution_card")
////    MobileElement activity_resolution_center_button;
////
////    @iOSXCUITFindBy(id = "activity_kebab_button")
////    @AndroidFindBy(id = "activity_kebab_button")
////    MobileElement activity_kebab_button;
////
////    @iOSXCUITFindBy(id = "activity_item_text")
////    @AndroidFindBy(id = "activity_item_text")
////    MobileElement activity_item_text;
////
////    @iOSXCUITFindBy(id = "activity_item_points")
////    @AndroidFindBy(id = "activity_item_points")
////    MobileElement activity_item_points;
////
////    @iOSXCUITFindBy(id = "activity_item_date")
////    @AndroidFindBy(id = "activity_item_date")
////    MobileElement activity_item_date;
////
////    @iOSXCUITFindBy(id = "activity_item_time")
////    @AndroidFindBy(id = "activity_item_time")
////    MobileElement activity_item_time;
////
////    @iOSXCUITFindBy(id = "activity_item")
////    @AndroidFindBy(id = "activity_item")
////    MobileElement activity_item;
////
////    @iOSXCUITFindBy(id = "webView")
////    @AndroidFindBy(id = "webView")
////    MobileElement screen;
////
////    @iOSXCUITFindBy(id = "main")
////    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.webkit.WebView\n")
////    MobileElement resolution_center;
////
////    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Done\"]")
////    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.webkit.WebView/android.webkit.WebView/android.view.View/android.view.View[3]/android.view.View/android.view.View[3]/android.view.View[1]\n")
////    MobileElement redeem_webpage;
////
////    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Done\"]")
////    @AndroidFindBy(xpath = "//XCUIElementTypeButton[@name=\"Done\"]")
////    MobileElement done_button;
//
//    public RewardsScreen(AppiumDriver driver) {
//        super(driver);
//    }
//
//    public boolean onRewardsPage() {
//        try {
//            return current_earnings_title.isDisplayed() && rewards_button.isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }

////    public boolean isMyActivityScreenDisplayed() {
////        try {
////            return activity_redeem_button.isDisplayed() && activity_resolution_center_button.isDisplayed();
////        } catch (Exception e) {
////            return false;
////        }
////    }
////
////    public boolean isMyActivityResolutionCenterDisplayed() {
////        try {
////            assertEquals(readXML.ReadLanguageString(readXML.getUserLanguage(), "current_earnings"), activity_redeem_title.getAttribute("value"));
////            TouchActions action = new TouchActions(driver);
////            action.scroll(screen, 10, 100);
////            action.perform();
////            return resolution_center.isDisplayed();
////        } catch (Exception e) {
////            return false;
////        }
////    }
//
//    public void tapOnMyActivityRedeemButton() {
//        activity_redeem_button.click();
//    }
//
//    public void tapOnMyActivityResolutionCenterButton() {
//        activity_resolution_center_button.click();
//    }
//
//    public void tapOnMyActivityKebabButton() {
//        activity_kebab_button.click();
//    }
//
//    public boolean isRedeemWebpageDisplayed() {
//        try {
//            driver.manage().timeouts().implicitlyWait(160, TimeUnit.SECONDS);
//            return redeem_webpage.isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public boolean IsRedeemButtonDisabled() {
//        if (activity_redeem_button.isEnabled()) {
//            return false;
//        } else {
//            return true;
//        }
//    }
//
//    public void TapOnRewardsButton() {
//        rewards_button.click();
//    }
//
//    public void tapOnDoneButton() {
//        done_button.click();
//    }
//
//    public void tapOnBackButton() {
//        driver.navigate().back();
//    }
