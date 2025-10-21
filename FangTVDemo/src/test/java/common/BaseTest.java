package common;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.remote.DesiredCapabilities;

public class BaseTest {
    protected AppiumDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    public void setUp() throws Exception {
        // Desired capabilities
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("platformVersion", "16");
        caps.setCapability("app", "D:\\MaiNguyen\\CONGTY\\FPT\\HOCTAP\\Java\\apk\\FangTV-v1.1.36(1037)-staging.apk");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("uiautomator2ServerInstallTimeout", 60000); // 60 giây

        // Khởi tạo Appium Driver
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Chờ tối đa 30 giây
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

