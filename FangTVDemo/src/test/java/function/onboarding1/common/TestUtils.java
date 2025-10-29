package function.onboarding1.common;


import org.example.utils.constants.ExcelConstants;
import org.example.utils.excel.ExcelUtils;
import org.example.utils.log.LogManager;
import org.testng.Assert;

import java.util.UUID;

public class TestUtils {

    private static final String SHEET_ONBOARDING = ExcelConstants.SHEET_ONBOARDING1 ;

    // Phương thức sinh UUID
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    // Phương thức ghi log và ghi kết quả vào Excel
    public static void logAndUpdateExcel(String testCase, String methodName, boolean result, String message) {
        String uuid = generateUUID();
        if (result) {
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, testCase, true);
            LogManager.logTestCaseResult(testCase, methodName, true, message + " - UUID: " + uuid);
        } else {
            ExcelUtils.updateExcelWithResult(SHEET_ONBOARDING, testCase, false);
            LogManager.logError(testCase, methodName, "Error: " + message + " - UUID: " + uuid);
        }
    }

//     Phương thức kiểm tra UI chung
    public static void verifyScreenUI(Object screen, String screenName, String testCase) {
        try {
            LogManager.logStart(testCase, "verifyScreenUI", "Bắt đầu kiểm tra UI của " + screenName);
            Assert.assertTrue(callMethod(screen, "isOnboardingImageDisplayed"), "Onboarding image not displayed.");
            Assert.assertTrue(callMethod(screen, "isHeaderDisplayed"), "Header not displayed.");
            Assert.assertTrue(callMethod(screen, "isDescriptionDisplayed"), "Description not displayed.");
            logAndUpdateExcel(testCase, "verifyScreenUI", true, screenName + " UI hiển thị đầy đủ");
        } catch (Exception e) {
            logAndUpdateExcel(testCase, "verifyScreenUI", false, "Lỗi khi kiểm tra UI của " + screenName + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

//     Phương thức chuyển màn hình chung
    public static void verifyScreenNavigation(Object currentScreen, Object nextScreen, String testCase, String screenName) {
        try {
            LogManager.logStart(testCase, "verifyScreenNavigation", "Bắt đầu kiểm tra chuyển sang " + screenName);
            invokeMethod(currentScreen, "clickContinueButton");

            Assert.assertTrue(callMethod(nextScreen, "isHeaderDisplayed"), screenName + " did not load.");
            logAndUpdateExcel(testCase, "verifyScreenNavigation", true, "Chuyển sang " + screenName + " thành công");
        } catch (Exception e) {
            logAndUpdateExcel(testCase, "verifyScreenNavigation", false, "Lỗi khi chuyển sang " + screenName + " Error: " + e.getMessage());
            Assert.fail("Test case failed: " + e.getMessage());
        }
    }

//     Phương thức gọi method (dùng Reflection)
    private static boolean callMethod(Object screen, String methodName) throws Exception {
        return (boolean) screen.getClass().getMethod(methodName).invoke(screen);
    }

    // Phương thức gọi method (dùng Reflection)
    private static void invokeMethod(Object screen, String methodName) throws Exception {
        screen.getClass().getMethod(methodName).invoke(screen);
    }
}

