package com.globaldocs.factory;

// Creator: Define el Factory Method
public abstract class DocumentProcessor {

    // Factory Method
    public abstract Document createDocument(String type);

    // Template Method para procesamiento por lotes
    public void processDocumentsBatch(String[] documentsTypes) {
        for (String type : documentsTypes) {
            Document doc = createDocument(type);
            System.out.println("\n--- Processing new document type: " + type + " ---");
            doc.validate();
            doc.process();
            doc.handleErrors();
        }
    }
}