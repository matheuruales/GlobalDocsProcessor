package com.globaldocs.factory;

public class ExcelDocument implements Document {
    @Override
    public void validate() {
        System.out.println("Validating Excel document...");
    }

    @Override
    public void process() {
        System.out.println("Processing Excel document in batch...");
    }

    @Override
    public void handleErrors() {
        System.out.println("Handling Excel document errors...");
    }
}