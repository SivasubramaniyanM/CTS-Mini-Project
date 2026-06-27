package com.selenium.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static String getData(String key) {

        try {
            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "\\TestData\\InputData.xlsx"
            );

            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet("Sheet1");

            for (Row row : sheet) {

                String excelKey = row.getCell(0).getStringCellValue();

                if (excelKey.equalsIgnoreCase(key)) {
                    String value = row.getCell(1).getStringCellValue();
                    workbook.close();
                    return value;
                }
            }

            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}