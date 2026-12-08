package org.howard.edu.lsp.finalexam.question2;

import java.util.concurrent.atomic.AtomicInteger;

public class DocumentRegistry {
    private final AtomicInteger count = new AtomicInteger();

    private DocumentRegistry() { }                      

    private static class Holder {                        
        private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    }

    public static DocumentRegistry getInstance() { return Holder.INSTANCE; }

    void increment() { count.incrementAndGet(); }        
    public int getCount() { return count.get(); }
}

