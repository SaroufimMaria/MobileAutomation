package com.qa.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.IOSMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.InputStream;
import java.net.URL;
import java.util.Properties;

@Test
public class DriverManager {
    protected AppiumDriver driver ;
    protected static Properties properties;
    InputStream inputStream;

    @Parameters({"platformName", "platformVersion", "deviceName"})
    @BeforeClass
    public void beforeTest(String platformName, String platformVersion, String deviceName) throws Exception{

        try{
            properties = new Properties();
            String propertiesFileName = "config.properties";

            inputStream = getClass().getClassLoader().getResourceAsStream(propertiesFileName);
            properties.load(inputStream);

            System.out.println("Starting Android");
            initializeDriver("Android");
            System.out.println("Ending Android");
            System.out.println("Starting iOS");
            initializeDriver("iOS");
            System.out.println("Ending iOS");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static AppiumDriver initializeDriver(String platformName) throws Exception { // (String platformVersion, String udid, String deviceName)

        switch (platformName) {
            case "Android":
                DesiredCapabilities androidCaps = new DesiredCapabilities();
                androidCaps.setCapability(MobileCapabilityType.PLATFORM_NAME, platformName);
                androidCaps.setCapability(MobileCapabilityType.DEVICE_NAME, "deviceName");
                androidCaps.setCapability(MobileCapabilityType.AUTOMATION_NAME, properties.getProperty("androidAutomationName"));
                androidCaps.setCapability(MobileCapabilityType.UDID, "RF8T3003G3N");
                androidCaps.setCapability("newCommandTimeout", 300);
                androidCaps.setCapability("appPackage",properties.getProperty("androidAppPackage"));
                URL url_Android = new URL( properties.getProperty("androidAppURL"));
                return new AndroidDriver(url_Android, androidCaps); // AppiumDriver androidDriver = new AndroidDriver(url_Android, androidCaps);

            case "iOS":
                DesiredCapabilities iOSCaps = new DesiredCapabilities();
                iOSCaps.setCapability(MobileCapabilityType.PLATFORM_NAME, platformName);
                iOSCaps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "16.2");
                iOSCaps.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone de Maria");
                iOSCaps.setCapability(MobileCapabilityType.AUTOMATION_NAME, properties.getProperty("iOSAutomationName"));
                iOSCaps.setCapability(MobileCapabilityType.UDID, "00008101-000235E23C06001E");
                iOSCaps.setCapability(IOSMobileCapabilityType.XCODE_ORG_ID, "H452J9G423");
                iOSCaps.setCapability(MobileCapabilityType.NO_RESET, true);
                iOSCaps.setCapability(IOSMobileCapabilityType.XCODE_SIGNING_ID, "iPhone Developer");
                iOSCaps.setCapability("newCommandTimeout", 300);
                iOSCaps.setCapability(IOSMobileCapabilityType.BUNDLE_ID, properties.getProperty("iOSBundleID")); // com.lightspeed.lifepointsv2
                iOSCaps.setCapability(IOSMobileCapabilityType.USE_NEW_WDA, true);
                // String appPath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "app" +  File.separator + "iOS.RealDevice.SauceLabs.Mobile.Sample.app.2.7.1.ipa" ;
                //caps.setCapability(MobileCapabilityType.APP, appPath);
                //caps.setCapability("appPackage", "com.kantarprofiles.lifepoints-v2");
                URL url_iOS = new URL(properties.getProperty("iOSAppURL")); // URL url = new URL("http://0.0.0.0:4723/wd/hub");
                return new IOSDriver(url_iOS, iOSCaps); // AppiumDriver iOSdriver = new IOSDriver(url_iOS, iOSCaps);

            default:
                throw new Exception("Invalid Platform");
        }
    }

}
