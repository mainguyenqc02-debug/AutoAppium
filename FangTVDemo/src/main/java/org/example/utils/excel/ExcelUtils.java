package org.example.utils.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.utils.constants.ExcelConstants;

import java.io.*;
import java.util.Iterator;

public class ExcelUtils {

    // Đường dẫn đến file Excel
    private static final String EXCEL_FILE_PATH = ExcelConstants.EXCEL_FILE_PATH;  // Đường dẫn đến file Excel

    /**
     * Cập nhật kết quả vào file Excel trong sheet cụ thể.
     *
     * @param sheetName Tên của sheet muốn cập nhật
     * @param tcId ID của test case
     * @param result Kết quả (TRUE hoặc FALSE)
     */
    public static void updateExcelWithResult(String sheetName, String tcId, boolean result) {
        System.out.println("Bắt đầu cập nhật kết quả vào Excel");
        File file = new File(EXCEL_FILE_PATH);

        // Kiểm tra nếu file không tồn tại, chỉ in thông báo và dừng lại
        if (!file.exists()) {
            System.out.println("File không tồn tại: " + EXCEL_FILE_PATH);
            return; // Dừng phương thức nếu file không tồn tại
        }

        try (FileInputStream fis = new FileInputStream(EXCEL_FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            // Lấy sheet theo tên truyền vào (sheetName)
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.createSheet(sheetName);
                // Tạo tiêu đề cho cột nếu sheet mới
                Row headerRow = sheet.createRow(0);
                headerRow.createCell(0).setCellValue("TC_ID");
                headerRow.createCell(13).setCellValue("Automated");
            }

            // Duyệt qua các dòng dữ liệu trong sheet
            Iterator<Row> rowIterator = sheet.iterator();
            boolean isTestCaseFound = false;

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Cell tcIdCell = row.getCell(0); // Cột TC_ID (index 0)

                if (tcIdCell != null && tcIdCell.getCellType() == CellType.STRING) {
                    // Kiểm tra nếu TC_ID khớp
                    if (tcIdCell.getStringCellValue().equals(tcId)) {
                        // Cập nhật cột "Automated" thành "TRUE" hoặc "FAIL"
                        Cell resultCell = row.createCell(13, CellType.STRING);
                        resultCell.setCellValue(result ? "OK" : "NG");
                        isTestCaseFound = true;
                        break;
                    }
                }
            }

            // Nếu không tìm thấy TC_ID, tạo dòng mới và cập nhật kết quả
            if (!isTestCaseFound) {
                int lastRowNum = sheet.getLastRowNum();
                Row newRow = sheet.createRow(lastRowNum + 1);
                newRow.createCell(0).setCellValue(tcId);
                newRow.createCell(13).setCellValue(result ? "OK" : "NG");
                System.out.println("Không tìm thấy TC_ID: " + tcId + ", thêm dòng mới với kết quả " + (result ? "TRUE" : "FAIL"));
            }

            // Lưu lại file Excel sau khi đã cập nhật
            try (FileOutputStream fos = new FileOutputStream(EXCEL_FILE_PATH)) {
                workbook.write(fos);
                System.out.println("Kết quả đã được cập nhật thành công!");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Tạo một file Excel mới nếu file không tồn tại hoặc bị trống
    private static void createNewExcelFile() {
        try (Workbook workbook = new XSSFWorkbook()) {
            // Tạo sheet mới và thêm tiêu đề
            Sheet sheet = workbook.createSheet("TestData2");  // Tạo sheet mặc định
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("TC_ID");
            headerRow.createCell(13).setCellValue("Automated");

            // Lưu file mới
            try (FileOutputStream fos = new FileOutputStream(EXCEL_FILE_PATH)) {
                workbook.write(fos);
                System.out.println("File Excel mới đã được tạo: " + EXCEL_FILE_PATH);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
