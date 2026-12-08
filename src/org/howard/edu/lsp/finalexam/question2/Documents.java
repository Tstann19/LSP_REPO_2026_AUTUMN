package org.howard.edu.lsp.finalexam.question2;

abstract class Document {
    /** Performs generation and returns the message. Throws on failure. */
    public abstract String generate();
}

class PdfDocument extends Document {
    @Override public String generate() { return "Generating PDF document"; }
}

class WordDocument extends Document {
    @Override public String generate() { return "Generating Word document"; }
}

class TextDocument extends Document {
    @Override public String generate() { return "Generating Text document"; }
}
