package org.howard.edu.lsp.finalexam.question2;

/**
 * A client class to demonstrate the DocumentGenerator functionality.
 */
public class DocumentGeneratorClient {
    public static void main(String[] args) {

        DocumentGenerator generator1 = new DocumentGenerator();
        DocumentGenerator generator2 = new DocumentGenerator();

        System.out.println(generator1.generate("PDF"));
        System.out.println(generator2.generate("WORD"));
        System.out.println(generator1.generate("TEXT"));
        System.out.println("Generator 1 count: " + generator1.getDocumentCount());
        System.out.println("Generator 2 count: " + generator2.getDocumentCount());
    }
}
