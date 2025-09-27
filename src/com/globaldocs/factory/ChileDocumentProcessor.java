package com.globaldocs.factory;

public class ChileDocumentProcessor extends DocumentProcessor {
    @Override
    public Document createDocument(String type) {
        switch (type.toLowerCase().trim()) {
            case "pdf": return new PDFDocument();
            case "word": return new WordDocument();
            case "excel": return new ExcelDocument();
            case "text": return new TextDocument();
            case "markdown": return new MarkdownDocument();
            default: throw new IllegalArgumentException("Unknown document type for Chile: " + type);
        }
    }
}