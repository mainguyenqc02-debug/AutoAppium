package config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeSuite;

public class AppiumDriverSetup {

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    // Đọc thông tin cấu hình từ file config.properties
    private Properties properties = new Properties();

    public AppiumDriverSetup() {
        try {
            FileInputStream inputStream = new FileInputStream("src/main/resources/config/config.properties");
            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @BeforeClass
    public void setUp() throws Exception {
        // Đọc các giá trị cấu hình từ file
        // Đọc các giá trị cấu hình từ file properties (ví dụ: từ file config.properties)
        String platformName = properties.getProperty("platformName");
        String deviceName = properties.getProperty("deviceName");
        String platformVersion = properties.getProperty("platformVersion");
        String appPath = properties.getProperty("appPath");
        String automationName = properties.getProperty("automationName");
        int uiautomator2ServerInstallTimeout = Integer.parseInt(properties.getProperty("uiautomator2ServerInstallTimeout"));
        String appiumServerURL = properties.getProperty("appiumServerURL");

        // Desired capabilities
        // Tạo đối tượng DesiredCapabilities để cấu hình các thông số cần thiết cho phiên làm việc
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", platformName); // Chỉ định tên nền tảng, ví dụ Android
        caps.setCapability("deviceName", deviceName); // Chỉ định tên thiết bị, ví dụ "emulator-5554"
        caps.setCapability("platformVersion", platformVersion); // Chỉ định phiên bản hệ điều hành, ví dụ "10.0"
        caps.setCapability("app", appPath); // Chỉ định đường dẫn đến file APK/IPA của ứng dụng
        caps.setCapability("automationName", automationName); // Chỉ định framework tự động hóa, ví dụ "UiAutomator2" cho Android
        caps.setCapability("uiautomator2ServerInstallTimeout", uiautomator2ServerInstallTimeout); // Cài đặt thời gian tối đa cài đặt server UiAutomator2 (thường là 60 giây)

        // Khởi tạo Appium Driver
        // Khởi tạo AndroidDriver với URL của Appium server và các desired capabilities đã cấu hình
        driver = new AndroidDriver(new URL(appiumServerURL), caps);

        // Khởi tạo đối tượng WebDriverWait với thời gian chờ tối đa là 30 giây
        // Điều này giúp đảm bảo phần tử được tìm thấy trong thời gian tối đa là 30 giây
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
//    @AfterSuite
//    @BeforeSuite
