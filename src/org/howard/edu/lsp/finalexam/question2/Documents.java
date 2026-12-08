package org.howard.edu.lsp.finalexam.question2;

/**
 * An abstract class representing a document that can be generated.
 */
abstract class Document {
    /** Performs generation and returns the message. Throws on failure. */
    public abstract String generate();
}

/**
 * Represents a PDF document that can be generated.
 */
class PdfDocument extends Document {
    @Override public String generate() { return "Generating PDF document"; }
}

/**
 * Represents a Word document that can be generated.
 */
class WordDocument extends Document {
    @Override public String generate() { return "Generating Word document"; }
}

/**
 * Represents a text document that can be generated.
 */
class TextDocument extends Document {
    @Override public String generate() { return "Generating Text document"; }
}
