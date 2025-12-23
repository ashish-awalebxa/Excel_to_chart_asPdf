package com.example.excelchartpdf.controller;

import com.example.excelchartpdf.service.ChartService;
import com.example.excelchartpdf.service.ExcelReaderService;
import com.example.excelchartpdf.service.PdfService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.Map;

@RestController
@RequestMapping("/report")
public class ReportController {
    private final ExcelReaderService excelReaderService;
    private final ChartService chartService;
    private final PdfService pdfService;
    public ReportController(
            ExcelReaderService excelReaderService, ChartService chartService,
            PdfService pdfService
    ){
        this.excelReaderService = excelReaderService;
        this.chartService = chartService;
        this.pdfService = pdfService;
    }

    @GetMapping("/generate")
    public String generate() throws Exception{
        Map<String,Integer> data = excelReaderService.readExcel("C:\\Users\\AshishSatishAwale\\Downloads\\excelchartpdf\\excelchartpdf\\data.xlsx");
        File chart = chartService.generateChart(data);
        pdfService.CreatePdf(chart,"Report.pdf");
        return "PDF Generated";
    }

}
