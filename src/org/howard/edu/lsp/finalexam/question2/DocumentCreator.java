package org.howard.edu.lsp.finalexam.question2;

interface DocumentCreator {
    Document createDocument();
}

class PdfDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new PdfDocument(); }
}

class WordDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new WordDocument(); }
}

class TextDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new TextDocument(); }
}
