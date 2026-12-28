import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.net.URL;

public class testNGTest {

    @Test
    public void invalid(){
        System.out.println("Test");
    }

    @BeforeClass
    public void data() {
        System.out.println("Before class start");
        System.out.println("Before class done");
    }

    @AfterClass
    public void test() {
        System.out.println("After class");
    }
}
