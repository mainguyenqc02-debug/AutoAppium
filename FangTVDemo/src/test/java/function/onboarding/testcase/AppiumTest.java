package function.onboarding.testcase;

import common.BaseTest;
import common.TextConstants;
import common.log.CsvLogger;
import excel.ExcelUtils1;
import function.onboarding.pages.Screen2Page;
import function.onboarding.pages.Screen1Page;
import function.onboarding.pages.Screen3Page;
import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import java.util.UUID;

public class AppiumTest extends BaseTest {
    private static final String SHEET_ONBOARDING = TextConstants.SHEET_ONBOARDING;
    private static final Logger logger = LoggerFactory.getLogger(AppiumTest1.class);

    // Đính kèm log vào Allure
    @Attachment(value = "Test Log", type = "text/plain")
    public static String attachLogFile(String logContent) {
        return logContent;
    }


    @Test(priority = 1)
    public void testScreen1UI() {
        String uuid = UUID.randomUUID().toString();
        try {
            String logMessage = "Test Case [TC_1] Start Bắt đầu kiểm tra UI của màn hình 1- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            Screen1Page screen1 = new Screen1Page(driver);

            Assert.assertTrue(screen1.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 1.");
            Assert.assertTrue(screen1.isHeaderDisplayed(), "Header on Screen 1 not displayed.");
            Assert.assertTrue(screen1.isDescriptionDisplayed(), "Description on Screen 1 not displayed.");

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_1]", true);

            logMessage = "Test Case [TC_1] PASSED ✅ Giao diện màn hình 1 hiển thị đầy đủ.- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_1]", "testScreen1UI", true, "UI displayed correctly on Screen 1");

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

        } catch (Exception e) {
            String logMessage = "Test Case [TC_1] FAILED ❌ Lỗi khi kiểm tra UI màn hình 1- UUID: " + uuid + " Error: " + e.getMessage();
            logger.error(logMessage);
            Reporter.log(logMessage);

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_1]", false);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_1]", "testScreen1UI", false, "Error: " + e.getMessage());

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testScreen1ToScreen2() {
        String uuid = UUID.randomUUID().toString();
        try {
            String logMessage = "Test Case [TC_2] Start Bắt đầu kiểm tra chuyển từ màn hình 1 sang màn hình 2- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            Screen1Page screen1 = new Screen1Page(driver);
            screen1.clickContinueButton();

            Screen2Page screen2 = new Screen2Page(driver);
            Assert.assertTrue(screen2.isHeaderDisplayed(), "Screen 2 did not load.");

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_2]", true);

            logMessage = "Test Case [TC_2] PASSED ✅ Chuyển sang màn hình 2 thành công. - UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_2]", "testScreen1ToScreen2", true, "Successfully navigated to Screen 2");

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

        } catch (Exception e) {
            String logMessage = "Test Case [TC_2] FAILED ❌ Lỗi khi chuyển sang màn hình 2- UUID: " + uuid + " Error: " + e.getMessage();
            logger.error(logMessage);
            Reporter.log(logMessage);

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_2]", false);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_2]", "testScreen1ToScreen2", false, "Error: " + e.getMessage());

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, dependsOnMethods = {"testScreen1ToScreen2"})
    public void testScreen2UI() {
        String uuid = UUID.randomUUID().toString();
        try {
            String logMessage = "Test Case [TC_3] Start Bắt đầu kiểm tra UI của màn hình 2- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            Screen2Page screen2 = new Screen2Page(driver);
            Assert.assertTrue(screen2.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 2.");
            Assert.assertTrue(screen2.isHeaderDisplayed(), "Header on Screen 2 not displayed.");
            Assert.assertTrue(screen2.isDescriptionDisplayed(), "Description on Screen 2 not displayed.");

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_3]", true);

            logMessage = "Test Case [TC_3] PASSED ✅ Giao diện màn hình 2 hiển thị đầy đủ.- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_3]", "testScreen2UI", true, "UI displayed correctly on Screen 2");

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

        } catch (Exception e) {
            String logMessage = "Test Case [TC_3] FAILED ❌ Lỗi khi kiểm tra UI màn hình 2- UUID: " + uuid + " Error: " + e.getMessage();
            logger.error(logMessage);
            Reporter.log(logMessage);

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_3]", false);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_3]", "testScreen2UI", false, "Error: " + e.getMessage());

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void testScreen2ToScreen3() {
        String uuid = UUID.randomUUID().toString();
        try {
            String logMessage = "Test Case [TC_4] Start Bắt đầu kiểm tra chuyển từ màn hình 2 sang màn hình 3- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            Screen2Page screen2 = new Screen2Page(driver);
            screen2.clickContinueButton();

            Screen3Page screen3 = new Screen3Page(driver);
            Assert.assertTrue(screen3.isHeaderDisplayed(), "Screen 3 did not load.");

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_4]", true);

            logMessage = "Test Case [TC_4] PASSED ✅ Chuyển sang màn hình 3 thành công.- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_4]", "testScreen2ToScreen3", true, "Successfully navigated to Screen 3");

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

        } catch (Exception e) {
            String logMessage = "Test Case [TC_4] FAILED ❌ Lỗi khi chuyển sang màn hình 3- UUID: " + uuid + " Error: " + e.getMessage();
            logger.error(logMessage);
            Reporter.log(logMessage);

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_4]", false);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_4]", "testScreen2ToScreen3", false, "Error: " + e.getMessage());

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 5, dependsOnMethods = {"testScreen2ToScreen3"})
    public void testScreen3UI() {
        String uuid = UUID.randomUUID().toString();
        try {
            String logMessage = "Test Case [TC_5] Start Bắt đầu kiểm tra UI của màn hình 3- UUID: " + uuid;
            logger.info(logMessage);
            Reporter.log(logMessage);

            Screen3Page screen3 = new Screen3Page(driver);
            Assert.assertTrue(screen3.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 3.");
            Assert.assertTrue(screen3.isHeaderDisplayed(), "Header on Screen 3 not displayed.");
            Assert.assertTrue(screen3.isDescriptionDisplayed(), "Description on Screen 3 not displayed.");

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_5]", true);

            logMessage = "Test Case [TC_5] PASSED ✅ Giao diện màn hình 3 hiển thị đầy đủ.- UUID: " + uuid;


            logger.info(logMessage);
            Reporter.log(logMessage);

            // Log the result into CSV
            CsvLogger.logTestCaseResult("[TC_5]", "testScreen3UI", true, "UI displayed correctly on Screen 3");

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

        } catch (Exception e) {

            String logMessage = "Test Case [TC_5] FAILED ❌ Lỗi khi kiểm tra UI màn hình 3- UUID:  " + uuid + " Error: " + e.getMessage();
            logger.error(logMessage);
            Reporter.log(logMessage);

            ExcelUtils1.updateExcelWithResult(SHEET_ONBOARDING, "[TC_5]", false);

            // Log kết quả vào CSV
            CsvLogger.logTestCaseResult("[TC_5]", "testScreen3UI", false, "Error: " + e.getMessage());

            // Đính kèm log vào Allure
            attachLogFile(logMessage);

            Assert.fail("Test case failed: " + e.getMessage());



        }
    }
}
