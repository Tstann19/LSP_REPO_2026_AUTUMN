package org.howard.edu.lsp.finalexam.question2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
/**
 * Unit tests for the DocumentGenerator class.
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        DocumentGenerator generator = new DocumentGenerator();

        String result = generator.generate("PDF");
        assertEquals("Generating PDF document", result);
    }
    
    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        DocumentGenerator generator = new DocumentGenerator();

        String result = generator.generate("WORD");
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        DocumentGenerator generator = new DocumentGenerator();

        String result = generator.generate("TEXT");
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentGenerator generator = new DocumentGenerator();

        DocumentRegistry registry1 = generator.getRegistry();
        DocumentRegistry registry2 = generator.getRegistry();

        assertNotNull(registry1);
        assertNotNull(registry2);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator generator1 = new DocumentGenerator();
        DocumentGenerator generator2 = new DocumentGenerator();
        DocumentGenerator generator3 = new DocumentGenerator();

        int initialCount = generator1.getDocumentCount();

        generator1.generate("PDF");
        generator2.generate("WORD");
        generator3.generate("TEXT");

        assertEquals(initialCount + 3, generator1.getDocumentCount());
        assertEquals(initialCount + 3, generator2.getDocumentCount());
        assertEquals(initialCount + 3, generator3.getDocumentCount());
        assertEquals(generator2.getDocumentCount(), generator1.getDocumentCount());
    }
}

