package framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import framework.models.LoginCaseData;

public class ExcelReader {

    public static Object[][] getData(String filePath, String sheetName) {
        List<LoginCaseData> rows = readSheet(filePath, sheetName);
        return rows.stream().map(item -> new Object[]{item}).toArray(Object[][]::new);
    }

    public static Object[][] getData(String filePath, List<String> sheetNames) {
        List<LoginCaseData> allRows = new ArrayList<>();
        for (String sheetName : sheetNames) {
            allRows.addAll(readSheet(filePath, sheetName));
        }
        return allRows.stream().map(item -> new Object[]{item}).toArray(Object[][]::new);
    }

    public static List<LoginCaseData> readSheet(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Không tìm thấy sheet: " + sheetName);
            }

            int lastRow = sheet.getLastRowNum();
            List<LoginCaseData> rows = new ArrayList<>();

            for (int r = 1; r <= lastRow; r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    continue;
                }

                String username = getCellValue(row.getCell(0));
                String password = getCellValue(row.getCell(1));
                String col3 = getCellValue(row.getCell(2));
                String description = getCellValue(row.getCell(3));

                String expectedUrl = "";
                String expectedError = "";

                if ("SmokeCases".equals(sheetName)) {
                    expectedUrl = col3;
                } else {
                    expectedError = col3;
                }

                rows.add(new LoginCaseData(sheetName, username, password, expectedUrl, expectedError, description));
            }
            return rows;

        } catch (IOException e) {
            throw new RuntimeException("Lỗi đọc Excel: " + filePath, e);
        }
    }

    /**
     * Xử lý cell null và 4 kiểu dữ liệu: STRING, NUMERIC, BOOLEAN, FORMULA.
     */
    public static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCachedFormulaResultType() == CellType.NUMERIC
                ? String.valueOf((long) cell.getNumericCellValue())
                : cell.getStringCellValue().trim();
            default -> "";
        };
    }
}
