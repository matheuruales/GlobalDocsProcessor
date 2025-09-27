package com.globaldocs.factory;

public class PDFDocument implements Document {
    @Override
    public void validate() {
        System.out.println("Validating PDF document...");
    }

    @Override
    public void process() {
        System.out.println("Processing PDF document in batch...");
    }

    @Override
    public void handleErrors() {
        System.out.println("Handling PDF document errors...");
    }
}