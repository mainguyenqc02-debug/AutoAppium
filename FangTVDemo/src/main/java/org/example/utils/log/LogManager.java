package org.example.utils.log;

import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.testng.Reporter;

public class LogManager {

    private static final Logger logger = LoggerFactory.getLogger(LogManager.class);

    // Phương thức đính kèm log vào Allure
    @Attachment(value = "Test Log", type = "text/plain")
    public static String attachLogFile(String logContent) {
        return logContent;
    }

    // Phương thức ghi log vào CSV (Giả sử bạn đã có lớp CsvLogger)
    public static void logTestCaseResult(String testCaseID, String methodName, boolean isPassed, String message) {
        String logMessage = String.format("Test Case [%s] %s - %s", testCaseID, isPassed ? "PASSED ✅" : "FAILED ❌", message);

        // Ghi vào console
        if (isPassed) {
            logger.info(logMessage);
        } else {
            logger.error(logMessage);
        }

        // Ghi vào TestNG Reporter
//        Reporter.log(logMessage);

        // Log kết quả vào CSV (Giả sử CsvLogger đã được định nghĩa)
        CsvLogger.logTestCaseResult(testCaseID, methodName, isPassed, message);

        // Đính kèm log vào Allure
        attachLogFile(logMessage);
    }

    // Phương thức ghi thông tin lỗi chung
    public static void logError(String testCaseID, String methodName, String errorMessage) {
        String logMessage = String.format("Test Case [%s] FAILED ❌ - Error: %s", testCaseID, errorMessage);
        logger.error(logMessage);
//        Reporter.log(logMessage);

        // Đính kèm log lỗi vào Allure
        attachLogFile(logMessage);
    }

    // Phương thức ghi thông tin thông báo bắt đầu test case
    public static void logStart(String testCaseID, String methodName, String message) {
        String logMessage = String.format("Test Case [%s] Start - %s", testCaseID, message);
        logger.info(logMessage);
//        Reporter.log(logMessage);
    }
}
