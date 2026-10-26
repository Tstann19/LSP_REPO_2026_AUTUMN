package org.howard.edu.lsp.midterm.crccards;

/*Fields: isbn, title, author, available. New books start available.
public Book(String isbn, String title, String author)
public String getIsbn()
public String getTitle()
public String getAuthor()
public boolean isAvailable()

public void borrowBook()
public void returnBook()
public String toString()
•	borrowBook() makes an available book unavailable; otherwise it throws IllegalStateException.
•	returnBook() makes an unavailable book available; otherwise it throws IllegalStateException.
•	Availability cannot be modified directly by other classes.
•	toString() format: B101 Effective Java by Joshua Bloch [AVAILABLE]. Use [BORROWED] when unavailable.
 */


public class Book {

    public String isbn;
    public String title;
    public String author;
    public boolean available;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed.");
        }
        available = false;
    }

    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book is already available.");
        }
        available = true;
    }

    public String toString() {
        return "B" + isbn + " " + title + " by " + author + " [" + (available ? "AVAILABLE" : "BORROWED") + "]";
    }

}
