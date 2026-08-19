package com.tutorialsninja.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

public class ExcelReader {

    public static Object[][] getTestData(String filePath, String sheetName) {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("Excel file not found at: " + filePath);
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file.");
            }

            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            ArrayList<Object[]> dataList = new ArrayList<>();
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                Object[] rowData = new Object[colCount];
                boolean hasValue = false;
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    String val = formatter.formatCellValue(cell).trim();
                    rowData[j] = val;
                    if (!val.isEmpty()) {
                        hasValue = true;
                    }
                }
                if (hasValue) {
                    dataList.add(rowData);
                }
            }

            Object[][] data = new Object[dataList.size()][colCount];
            for (int i = 0; i < dataList.size(); i++) {
                data[i] = dataList.get(i);
            }
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading Excel data from " + filePath + ": " + e.getMessage());
        }
    }
}
