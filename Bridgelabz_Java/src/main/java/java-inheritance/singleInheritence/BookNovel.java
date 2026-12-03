/*
 * Java Inheritance - Single Inheritance
 * Problem: Book and Novel
 * Create a Book class and Novel subclass. Novel adds genre and displays complete info.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

class Novel extends Book {
    String genre;

    Novel(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

    /* Display novel details */
    void displayNovel() {
        displayBook();
        System.out.println("Genre: " + genre);
    }
}

public class BookNovel {
    public static void main(String[] args) {
        Novel novel = new Novel("The Alchemist", "Paulo Coelho", "Fiction");
        novel.displayNovel();
    }
}
