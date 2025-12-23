package com.example.excelchartpdf.service;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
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

        for(int i = 0; i<= sheet.getLastRowNum();i++){
            Row  row = sheet.getRow(i);
            data.put(
              row.getCell(0).getStringCellValue(),
                    (int) row.getCell(1).getNumericCellValue()
            );
        }

        workbook.close();
        return data;

//        return Map.of();
    }
}
