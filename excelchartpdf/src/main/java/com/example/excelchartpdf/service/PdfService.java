package com.example.excelchartpdf.service;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class PdfService {
    public void CreatePdf(File image, String output) throws Exception{
        PdfWriter writer = new PdfWriter(output);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("Sales Report"));
        document.add(new Image(ImageDataFactory.create(image.getAbsolutePath())).setAutoScale(true));
        document.close();

    }
}
