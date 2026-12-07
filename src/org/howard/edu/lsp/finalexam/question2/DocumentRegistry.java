package org.howard.edu.lsp.finalexam.question2;

public class DocumentRegistry {
    private int documentCount = 0;
    public void recordDocument() { documentCount++; }
    public int getDocumentCount() { return documentCount; }
}

