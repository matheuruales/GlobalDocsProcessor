package com.globaldocs.factory;

public class MexicoDocumentProcessor extends DocumentProcessor {
    @Override
    public Document createDocument(String type) {
        // Aquí se podrían aplicar reglas específicas de México
        switch (type.toLowerCase()) {
            case "pdf": return new PDFDocument();
            case "word": return new WordDocument();
            case "excel": return new ExcelDocument();
            case "text": return new TextDocument();
            case "markdown": return new MarkdownDocument();
            default: throw new IllegalArgumentException("Unknown document type for Mexico: " + type);
        }
    }
}