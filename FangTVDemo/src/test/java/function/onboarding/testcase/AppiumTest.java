package function.onboarding.testcase;

import config.AppiumDriverSetup;
import function.onboarding.pages.Screen1Page;
import function.onboarding.pages.Screen2Page;
import function.onboarding.pages.Screen3Page;
import org.example.utils.constants.ExcelConstants;
import org.example.utils.excel.ExcelUtils;
import org.example.utils.log.LogManager;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class AppiumTest extends AppiumDriverSetup {
    private static final String SHEET_ONBOARDING = ExcelConstants.SHEET_ONBOARDING;
    // Phương thức này sẽ giúp sinh UUID cho mỗi test case
    private String generateUUID() {
        return UUID.randomUUID().toString();
    }

    @Test(priority = 1)
    public void testScreen1UI() {
        String uuid = generateUUID();
        try {
            // Ghi log test case bắt đầu
            LogManager.logStart("[TC_1]", "testScreen1UI", "Bắt đầu kiểm tra UI của màn hình 1 - UUID: " + uuid);

            Screen1Page screen1 = new Screen1Page(driver);

            // Kiểm tra UI của màn hình 1
            Assert.assertTrue(screen1.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 1.");
            Assert.assertTrue(screen1.isHeaderDisplayed(), "Header on Screen 1 not displayed.");
            Assert.assertTrue(screen1.isDescriptionDisplayed(), "Description on Screen 1 not displayed.");

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_1]", true);
            // Ghi log kết quả thành công
            LogManager.logTestCaseResult("[TC_1]", "testScreen1UI", true, "Giao diện màn hình 1 hiển thị đầy đủ - UUID: " + uuid);

        } catch (Exception e) {
            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_1]", false);
            // Ghi log khi gặp lỗi
            LogManager.logError("[TC_1]", "testScreen1UI", "Lỗi khi kiểm tra UI màn hình 1 - UUID: " + uuid + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testScreen1ToScreen2() {
        String uuid = generateUUID();
        try {
            // Ghi log test case bắt đầu
            LogManager.logStart("[TC_2]", "testScreen1ToScreen2", "Bắt đầu kiểm tra chuyển từ màn hình 1 sang màn hình 2 - UUID: " + uuid);

            Screen1Page screen1 = new Screen1Page(driver);
            screen1.clickContinueButton();

            Screen2Page screen2 = new Screen2Page(driver);
            Assert.assertTrue(screen2.isHeaderDisplayed(), "Screen 2 did not load.");

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_2]", true);

            // Ghi log kết quả thành công
            LogManager.logTestCaseResult("[TC_2]", "testScreen1ToScreen2", true, "Chuyển sang màn hình 2 thành công - UUID: " + uuid);

        } catch (Exception e) {

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_2]", false);

            // Ghi log khi gặp lỗi
            LogManager.logError("[TC_2]", "testScreen1ToScreen2", "Lỗi khi chuyển sang màn hình 2 - UUID: " + uuid + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, dependsOnMethods = {"testScreen1ToScreen2"})
    public void testScreen2UI() {
        String uuid = generateUUID();
        try {
            // Ghi log test case bắt đầu
            LogManager.logStart("[TC_3]", "testScreen2UI", "Bắt đầu kiểm tra UI của màn hình 2 - UUID: " + uuid);

            Screen2Page screen2 = new Screen2Page(driver);
            Assert.assertTrue(screen2.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 2.");
            Assert.assertTrue(screen2.isHeaderDisplayed(), "Header on Screen 2 not displayed.");
            Assert.assertTrue(screen2.isDescriptionDisplayed(), "Description on Screen 2 not displayed.");

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_3]", true);

            // Ghi log kết quả thành công
            LogManager.logTestCaseResult("[TC_3]", "testScreen2UI", true, "Giao diện màn hình 2 hiển thị đầy đủ - UUID: " + uuid);

        } catch (Exception e) {
            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_3]", false);

            // Ghi log khi gặp lỗi
            LogManager.logError("[TC_3]", "testScreen2UI", "Lỗi khi kiểm tra UI màn hình 2 - UUID: " + uuid + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void testScreen2ToScreen3() {
        String uuid = generateUUID();
        try {
            // Ghi log test case bắt đầu
            LogManager.logStart("[TC_4]", "testScreen2ToScreen3", "Bắt đầu kiểm tra chuyển từ màn hình 2 sang màn hình 3 - UUID: " + uuid);

            Screen2Page screen2 = new Screen2Page(driver);
            screen2.clickContinueButton();

            Screen3Page screen3 = new Screen3Page(driver);
            Assert.assertTrue(screen3.isHeaderDisplayed(), "Screen 3 did not load.");

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_4]", true);

            // Ghi log kết quả thành công
            LogManager.logTestCaseResult("[TC_4]", "testScreen2ToScreen3", true, "Chuyển sang màn hình 3 thành công - UUID: " + uuid);

        } catch (Exception e) {
            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_4]", false);

            // Ghi log khi gặp lỗi
            LogManager.logError("[TC_4]", "testScreen2ToScreen3", "Lỗi khi chuyển sang màn hình 3 - UUID: " + uuid + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

    @Test(priority = 5, dependsOnMethods = {"testScreen2ToScreen3"})
    public void testScreen3UI() {
        String uuid = generateUUID();
        try {
            // Ghi log test case bắt đầu
            LogManager.logStart("[TC_5]", "testScreen3UI", "Bắt đầu kiểm tra UI của màn hình 3 - UUID: " + uuid);

            Screen3Page screen3 = new Screen3Page(driver);
            Assert.assertTrue(screen3.isOnboardingImageDisplayed(), "Onboarding image not displayed on Screen 3.");
            Assert.assertTrue(screen3.isHeaderDisplayed(), "Header on Screen 3 not displayed.");
            Assert.assertTrue(screen3.isDescriptionDisplayed(), "Description on Screen 3 not displayed.");

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_5]", true);

            // Ghi log kết quả thành công
            LogManager.logTestCaseResult("[TC_5]", "testScreen3UI", true, "Giao diện màn hình 3 hiển thị đầy đủ - UUID: " + uuid);

        } catch (Exception e) {

            // Cập nhật kết quả vào file Excel
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, "[TC_5]", false);

            // Ghi log khi gặp lỗi
            LogManager.logError("[TC_5]", "testScreen3UI", "Lỗi khi kiểm tra UI màn hình 3 - UUID: " + uuid + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }
}
