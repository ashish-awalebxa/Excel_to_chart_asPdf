package com.example.excelchartpdf.service;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Map;

@Service
public class ChartService {

    public File generateBarChart(
            Map<String, Map<String, Double>> data) throws Exception {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        data.forEach((label, seriesMap) -> {
            seriesMap.forEach((series, value) -> {
                dataset.addValue(value, series, label);
            });
        });

        JFreeChart chart = ChartFactory.createBarChart(
                "Report",
                "Category",
                "Value",
                dataset
        );

        File file = new File("chart.png");
        ChartUtils.saveChartAsPNG(file, chart, 700, 450);
        return file;
    }
}
