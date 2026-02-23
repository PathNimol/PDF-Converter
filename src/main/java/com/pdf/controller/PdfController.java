package com.pdf.controller;

import java.io.ByteArrayInputStream;

import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdf.services.PdfService;

@RestController
public class PdfController {

    @Autowired
    private PdfService pdfService;

//    @PostMapping("/createPdf")
//    public ResponseEntity<InputStreamResource> createPdf() {
//
//        ByteArrayInputStream pdf = pdfService.createPdf();
//        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.add("Content-Disposition", "attachment; filename=employees.pdf");
//        return ResponseEntity
//                .ok()
//                .headers(httpHeaders)
//                .contentType(MediaType.APPLICATION_PDF)
//                .body(new InputStreamResource(pdf));
//    }

        @GetMapping("/download")
        public ResponseEntity<Resource> downloadPdf() {
            ByteArrayInputStream pdf = pdfService.createPdf();

            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=techarchitect.pdf");

            return ResponseEntity
                    .ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new InputStreamResource(pdf));
        }
    }
