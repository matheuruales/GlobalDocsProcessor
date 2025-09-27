package com.globaldocs.factory;

public class TextDocument implements Document {
    @Override
    public void validate() {
        System.out.println("Validating Text document...");
    }

    @Override
    public void process() {
        System.out.println("Processing Text document in batch...");
    }

    @Override
    public void handleErrors() {
        System.out.println("Handling Text document errors...");
    }
}