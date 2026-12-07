package org.howard.edu.lsp.finalexam.question2;


public class DocumentGenerator {
    private DocumentRegistry registry = new DocumentRegistry();
    public String generate(String type) {
        String result;
        if (type.equalsIgnoreCase("PDF")) {
            result = "Generating PDF document";
        } else if (type.equalsIgnoreCase("WORD")) {
            result = "Generating Word document";
        } else if (type.equalsIgnoreCase("TEXT")) {
            result = "Generating Text document";
        } else {
            throw new IllegalArgumentException("Unsupported document type");
        }
        registry.recordDocument();
        return result;
    }
    public int getDocumentCount() { return registry.getDocumentCount(); }
}
