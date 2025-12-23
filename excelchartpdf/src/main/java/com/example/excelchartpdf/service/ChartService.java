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
    public File generateChart(Map<String,Integer> data) throws Exception{
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        data.forEach((k,v)->{
            dataset.addValue(v,"Sales",v);
        });
        JFreeChart chart = ChartFactory.createBarChart(
                "Monthly Sales",
                "Month",
                "Amount",
                dataset
        );
        File file = new File("chart.png");
        ChartUtils.saveChartAsPNG(file,chart,600,400);
        return file;



//        return null;
    }
}
