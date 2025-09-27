package com.globaldocs.factory;

public class WordDocument implements Document {
    @Override
    public void validate() {
        System.out.println("Validating Word document...");
    }

    @Override
    public void process() {
        System.out.println("Processing Word document in batch...");
    }

    @Override
    public void handleErrors() {
        System.out.println("Handling Word document errors...");
    }
}