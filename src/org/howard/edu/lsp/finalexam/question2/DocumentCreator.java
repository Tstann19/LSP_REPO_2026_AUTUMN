package org.howard.edu.lsp.finalexam.question2;

/**
 * An interface for creating documents.
 */
interface DocumentCreator {
    Document createDocument();
}
/**
 * A creator class for generating PDF documents.
 */
class PdfDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new PdfDocument(); }
}

/**
 * A creator class for generating Word documents.
 */
class WordDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new WordDocument(); }
}

/**
 * A creator class for generating text documents.
 */
class TextDocumentCreator implements DocumentCreator {
    @Override public Document createDocument() { return new TextDocument(); }
}
