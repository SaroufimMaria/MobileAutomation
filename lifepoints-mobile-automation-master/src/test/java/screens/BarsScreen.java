package screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import runners.BaseTest;

import java.util.HashMap;
import java.util.Map;

public class BarsScreen extends BaseTest {

    // #############################################################################################
    // Navigation Bar

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_lp_logo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_myProfile;

    // #############################################################################################
    // Tab bar

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_surveys_tab;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_rewards_tab;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_community_tab;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement dashboard_help_tab;

    // #############################################################################################
    // Drawer

    @iOSXCUITFindBy(accessibility = "")
    WebElement drawer_x_button;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_myProfile;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_DataUsageAndPreferences;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_MembershipTermsAndConditions;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_PanelPrivacyPolicy;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_RewardsProgramTerms;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_signOut;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_facebookLogo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_twitterLogo;

    @iOSXCUITFindBy(accessibility = "")
    @AndroidFindBy(id = "")
    WebElement drawer_instagramLogo;

    public BarsScreen isLogoDisplayed() throws Exception{
        if(displayed(dashboard_lp_logo) == false){
            throw new Exception("The LifePoints logo is not displayed on the navigation bar");
        }
        return this;
    }

    public BarsScreen clickLifePointsLogo(){
        clickElement(dashboard_myProfile);
        return this;
    }

    public BarsScreen clickMyProfileIcon(){
        clickElement(dashboard_lp_logo);
        return this;
    }

    public BarsScreen isDrawerOpen() throws Exception{
        if(displayed(drawer_myProfile) == false){
            throw new Exception("The drawer did not open after clicking the my profile icon");
        }
        return this;
    }

    public BarsScreen closeDrawer() throws Exception{
        if(displayed(drawer_myProfile)){
            clickElement(drawer_x_button);
        }
        return this;
    }

    public DashboardScreen accessSurveysTab(){
        clickElement(dashboard_surveys_tab);
        return new DashboardScreen();
    }

    public RewardsScreen accessRewardsTab(){
        clickElement(dashboard_rewards_tab);
        return new RewardsScreen();
    }

    public CommunityScreen accessCommunityTab(){
        clickElement(dashboard_community_tab);
        return new CommunityScreen();
    }

    public HelpCenterScreen accessHelpTab(){
        clickElement(dashboard_help_tab);
        return new HelpCenterScreen();
    }

    public MyProfileScreen accessMyProfileSection(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_myProfile);
        return new MyProfileScreen();
    }

    public WebViewScreen accessDataUsageAndPreferencesSection(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_DataUsageAndPreferences);
        return new WebViewScreen();
    }

    public WebViewScreen accessMembershipTermsAndConditionsSection(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_MembershipTermsAndConditions);
        return new WebViewScreen();
    }

    public WebViewScreen accessPanelPrivacyPolicySection(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_PanelPrivacyPolicy);
        return new WebViewScreen();
    }

    public WebViewScreen accessRewardsProgramTermsSection(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_RewardsProgramTerms);
        return new WebViewScreen();
    }

    public SignInScreen signOut(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_signOut);
        return new SignInScreen();
    }

    public WebViewScreen accessFacebookWeb(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_facebookLogo);
        return new WebViewScreen();
    }

    public WebViewScreen accessTwitterWeb(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_twitterLogo);
        return new WebViewScreen();
    }

    public WebViewScreen accessInstagramWeb(){
        clickElement(dashboard_myProfile);
        clickElement(drawer_instagramLogo);
        return new WebViewScreen();
    }

    public BarsScreen checkBarsTranslations() throws Exception {

        WebElement texts[] = {dashboard_surveys_tab, dashboard_rewards_tab, dashboard_community_tab, dashboard_community_tab};
        String trans[] = {" ", " ", " ", " "};

        for(int i = 0 ; i < texts.length; i++){
            checkTranslation(texts[i], trans[i]);
        }
//        if (dashboard_surveys_tab.getText().compareTo() != 0) {
//            throw new Exception("The surveys tab text do not match the translation file");
//        }
//        if (dashboard_rewards_tab.getText().compareTo() != 0) {
//            throw new Exception("The rewards tab text do not match the translation file");
//        }
//        if (dashboard_community_tab.getText().compareTo() != 0) {
//            throw new Exception("The community tab text do not match the translation file");
//        }
//        if (dashboard_community_tab.getText().compareTo() != 0) {
//            throw new Exception("The help tab text do not match the translation file");
//        }
        return this;
    }

    public BarsScreen checkDrawerTranslations() throws Exception {
        clickElement(dashboard_myProfile);
        WebElement texts[] = {drawer_myProfile, drawer_DataUsageAndPreferences, drawer_MembershipTermsAndConditions, drawer_PanelPrivacyPolicy, drawer_RewardsProgramTerms, drawer_signOut};
        String trans[] = {" ", " ", " ", " "};
//        if (dashboard_surveys_tab.getText().compareTo() != 0) {
//            throw new Exception("The my profile text section of the drawer do not match the translation file");
//        }
//        if (drawer_DataUsageAndPreferences.getText().compareTo() != 0) {
//            throw new Exception("The data and usage preferences hyperlink text section of the drawer do not match the translation file");
//        }
//        if (drawer_MembershipTermsAndConditions.getText().compareTo() != 0) {
//            throw new Exception("The membership terms and preferences hyperlink text section of the drawer do not match the translation file");
//        }
//        if (drawer_PanelPrivacyPolicy.getText().compareTo() != 0) {
//            throw new Exception("The panel privacy policy hyperlink text section of the drawer do not match the translation file");
//        }
//        if (drawer_RewardsProgramTerms.getText().compareTo() != 0) {
//            throw new Exception("The rewards program terms hyperlink text section of the drawer do not match the translation file");
//        }
//        if (drawer_signOut.getText().compareTo() != 0) {
//            throw new Exception("The sign out button text section of the drawer do not match the translation file");
//        }
        return this;
    }

}
