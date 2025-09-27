package com.globaldocs.factory;

public class MarkdownDocument implements Document {
    @Override
    public void validate() {
        System.out.println("Validating Markdown document...");
    }

    @Override
    public void process() {
        System.out.println("Processing Markdown document in batch...");
    }

    @Override
    public void handleErrors() {
        System.out.println("Handling Markdown document errors...");
    }
}