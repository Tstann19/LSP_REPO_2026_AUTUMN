package org.howard.edu.lsp.midterm.crccards;

import java.util.List;
import java.util.ArrayList;

/**
 * Represents a library of books.
 */
public class Library {
    
    private List<Book> books;
    private int borrowedCount;
    private static final int MAX_BORROWED = 3;

    /**
    * Constructs a new Library.
    */
    public Library() {
        this.books = new ArrayList<>();
        this.borrowedCount = 0;
    }

    /**
     * Adds a book to the library.
     *  
     * @Throws IllegalArgumentException if a book with the same ISBN already exists.
     * @param book
     */
    public void addBook(Book book) {
        if (findBook(book.getIsbn()) != null) {
            throw new IllegalArgumentException("Duplicate ISBN: " + book.getIsbn());
        }
        books.add(book);
    }

    /**
     * Finds a book by its ISBN.
     * 
     * @Throws IllegalArgumentException if no book with the given ISBN exists.
     * @param isbn
     * @return the Book with the given ISBN, or null if not found
     */
    public Book findBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Borrows a book by its ISBN. Increments the borrowed count.
     * 
     * @Throws IllegalArgumentException if no book with the given ISBN exists.
     * @Throws IllegalStateException if the maximum number of borrowed books is reached.
     * @param isbn
     */
    public void borrowBook(String isbn) {
        Book b = findBook(isbn);
        if (b == null) {
            throw new IllegalArgumentException("No book with ISBN: " + isbn);
        }
        if (borrowedCount >= MAX_BORROWED) {
            throw new IllegalStateException("Borrow limit of " + MAX_BORROWED + " reached.");
        }
        b.borrowBook();      
        borrowedCount++;
    }

    /**
     * Returns a book by its ISBN. Decrements the borrowed count.
     * 
     * @param isbn
     */
    public void returnBook(String isbn) {
        Book b = findBook(isbn);
        if (b == null) {
            throw new IllegalArgumentException("No book with ISBN: " + isbn);
        }
        b.returnBook();      
        borrowedCount--;
    }

    /**
     * Returns a list of all available books in the library.
     * 
     * @return a list of available books
     */
    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.isAvailable()) {
                result.add(b);
            }
        }
        return result;
    }

    /**
     * Returns a list of books by a specific author.
     * 
     * @param author
     * @return a list of books by the given author
     */
    public List<Book> getBooksByAuthor(String author) {
        List<Book> authorBooks = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equals(author)) {
                authorBooks.add(b);
            }
        }
        return authorBooks;
    }

    /**
     * Returns a list of all books in the library, sorted by ISBN.
     * 
     * @return a list of books sorted by ISBN
     */
    public List<Book> getBooksSortedByIsbn() {
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort((b1, b2) -> b1.getIsbn().compareTo(b2.getIsbn()));
        return sortedBooks;
    }

    /**
     * Returns the current number of borrowed books.
     * 
     * @return the number of borrowed books
     */
    public int getBorrowedBookCount() {
        return borrowedCount;
    }
}