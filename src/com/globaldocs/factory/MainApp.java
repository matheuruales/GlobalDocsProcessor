package com.globaldocs.factory;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== GlobalDocs Document Processor ====");
        System.out.print("Enter country (colombia/mexico/argentina/chile): ");
        String country = scanner.nextLine().toLowerCase();

        DocumentProcessor processor;

        switch (country) {
            case "colombia":
                processor = new ColombiaDocumentProcessor();
                break;
            case "mexico":
                processor = new MexicoDocumentProcessor();
                break;
            case "argentina":
                processor = new ArgentinaDocumentProcessor();
                break;
            case "chile":
                processor = new ChileDocumentProcessor();
                break;
            default:
                System.out.println("Country not supported!");
                scanner.close();
                return;
        }

        System.out.println("Enter document types separated by commas (pdf, word, excel, text, markdown):");
        String[] docTypes = scanner.nextLine().split(",");

        processor.processDocumentsBatch(docTypes);
        scanner.close();
    }
}