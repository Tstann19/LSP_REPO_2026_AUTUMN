package org.howard.edu.lsp.finalexam.question2;

import java.util.HashMap;
import java.util.Map;

/**
 * A class that generates documents of various types and keeps track of the count.
 */
public class DocumentGenerator {

    // Shared by all generators, so adding a type doesn't touch any creator class
    private static final Map<String, DocumentCreator> CREATORS = new HashMap<>();
    static {
        CREATORS.put("PDF",  new PdfDocumentCreator());
        CREATORS.put("WORD", new WordDocumentCreator());
        CREATORS.put("TEXT", new TextDocumentCreator());
    }

    private final DocumentRegistry registry = DocumentRegistry.getInstance();

    public String generate(String type) {
        DocumentCreator creator = CREATORS.get(type.toUpperCase());
        if (creator == null) {
            throw new IllegalArgumentException("Unsupported document type: " + type);
        }
        Document doc = creator.createDocument();
        String message = doc.generate();   // if this throws, no increment
        registry.increment();              // once per successful generation
        return message;
    }

    public int getDocumentCount() {
        return registry.getCount();
    }

    public DocumentRegistry getRegistry() {
        return registry;
    }
}

