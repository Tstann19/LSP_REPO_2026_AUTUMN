package org.howard.edu.lsp.midterm.crccards;

/**
 * Represents a book in the library.
 */
public class Book {

    private String isbn;
    private String title;
    private String author;
    private boolean available;

    /**
     * Constructs a new Book with the given ISBN, title, and author. 
     * The book is initially available.
     * 
     * @param isbn
     * @param title
     * @param author
     */
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    /**
     * Returns the ISBN of the book.
     * @return
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Returns the title of the book.
     * @return
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the author of the book.
     * @return
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns true if the book is available, false otherwise.
     * @return
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Marks the book as borrowed. 
     * @Throws IllegalStateException if the book is already borrowed.
     */
    public void borrowBook() {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed.");
        }
        available = false;
    }

    /**
     * Marks the book as returned.
     * @Throws IllegalStateException if the book is already available.
     */
    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book is already available.");
        }
        available = true;
    }

    /**
     * Returns a string representation of the book in the format:
     * "ISBN Title by Author [AVAILABLE]" or "[BORROWED]" if not available.
     */
    @Override 
    public String toString() {
        return isbn + " " + title + " by " + author + " [" + (available ? "AVAILABLE" : "BORROWED") + "]";
    }

}
