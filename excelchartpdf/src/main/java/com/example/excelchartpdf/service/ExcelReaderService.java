package com.example.excelchartpdf.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ExcelReaderService {
    public Map<String,Integer> readExcel(String path) throws Exception{
        Map<String,Integer> data = new LinkedHashMap<>();
        Workbook workbook = new XSSFWorkbook(new FileInputStream(path));
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);

            String month = row.getCell(0).getStringCellValue();

            Cell cell = row.getCell(1);
            int sales;

            if (cell.getCellType() == CellType.NUMERIC) {
                sales = (int) cell.getNumericCellValue();
            } else {
                sales = Integer.parseInt(cell.getStringCellValue().trim());
            }

            data.put(month, sales);
        }


        workbook.close();
        return data;

//        return Map.of();
    }
}
