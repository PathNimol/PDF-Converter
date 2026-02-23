package com.pdf.services;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import com.lowagie.text.*;
import com.pdf.entity.Employee;
import com.pdf.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lowagie.text.pdf.PdfWriter;

@Service
public class PdfService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Logger getLogger() {
        return logger;
    }

    public void setLogger(Logger logger) {
        this.logger = logger;
    }

    private Logger logger = LoggerFactory.getLogger(PdfService.class);

    public ByteArrayInputStream createPdf() {
        List<Employee> employees = employeeRepository.findAll();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document = new Document();
        try{
            PdfWriter.getInstance(document, outputStream);
            document.open();
        }catch(DocumentException de){
            throw new RuntimeException(de);
        }

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
        document.add(new Paragraph("Employee Report", titleFont));
        document.add(new Paragraph(" "));

        // STEP 3: Loop through DB data and add to PDF
        Font rowFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
        for (Employee emp : employees) {
            String line = emp.getId() + " | " + emp.getName() +
                    " | " + emp.getDepartment() +
                    " | $" + emp.getSalary();
            document.add(new Paragraph(line, rowFont));
        }

        document.close();
        return new ByteArrayInputStream(outputStream.toByteArray());
    }

}
