package org.howard.edu.lsp.finalexam.question2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class DocumentGeneratorTest {
    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating PDF document", result);
    }
    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating Word document", result);
    }
    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        // TODO
        String result = null;
        assertEquals("Generating Text document", result);
    }
    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        // TODO
        DocumentRegistry registry1 = null;
        DocumentRegistry registry2 = null;
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }
    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        // TODO
        int initialCount = 0;
        int finalCount = 0;
        assertEquals(3, finalCount - initialCount);
    }
}

