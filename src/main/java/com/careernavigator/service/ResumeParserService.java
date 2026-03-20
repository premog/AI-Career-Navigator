package com.careernavigator.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class ResumeParserService {

    public String parseResume(MultipartFile file) throws IOException {
        String filename = file.getOriginalFilename();
        if (filename == null) throw new IOException("Uploaded file has no name");

        String lower = filename.toLowerCase();
        if (lower.endsWith(".pdf")) return parsePdf(file);
        else if (lower.endsWith(".docx")) return parseDocx(file);
        else if (lower.endsWith(".txt")) return new String(file.getBytes());
        else throw new IOException("Unsupported format. Upload PDF, DOCX, or TXT.");
    }

    private String parsePdf(MultipartFile file) throws IOException {
        try (PDDocument doc = Loader.loadPDF(file.getBytes())) {
            return new PDFTextStripper().getText(doc);
        }
    }

    private String parseDocx(MultipartFile file) throws IOException {
        try (InputStream is = file.getInputStream(); XWPFDocument doc = new XWPFDocument(is)) {
            StringBuilder sb = new StringBuilder();
            for (XWPFParagraph p : doc.getParagraphs()) sb.append(p.getText()).append("\n");
            return sb.toString();
        }
    }
}
