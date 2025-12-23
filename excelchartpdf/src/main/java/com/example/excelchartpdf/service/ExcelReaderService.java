package com.example.excelchartpdf.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ExcelReaderService {

    public Map<String, Map<String, Double>> readExcel(String filePath) throws Exception {

        Map<String, Map<String, Double>> result = new LinkedHashMap<>();

        InputStream is =
                getClass().getClassLoader().getResourceAsStream(filePath);

        if (is == null) {
            throw new FileNotFoundException("File not found in classpath: " + filePath);
        }

        Workbook workbook = new XSSFWorkbook(is);

        Sheet sheet = workbook.getSheetAt(0);

        Row headerRow = sheet.getRow(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);
            String label = row.getCell(0).getStringCellValue();

            Map<String, Double> values = new LinkedHashMap<>();

            for (int j = 1; j < headerRow.getLastCellNum(); j++) {

                String seriesName = headerRow.getCell(j).getStringCellValue();
                Cell cell = row.getCell(j);

                double value;

                if (cell.getCellType() == CellType.NUMERIC) {
                    value = cell.getNumericCellValue();
                } else {
                    value = Double.parseDouble(cell.getStringCellValue().trim());
                }

                values.put(seriesName, value);
            }

            result.put(label, values);
        }

        workbook.close();
        return result;
    }
}
