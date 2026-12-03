/*
 * Java Classes and Objects, Level 1
 * Program to Display Movie Details
 * Problem Statement: Write a program to create a Movie class with attributes
 * title, genre, and rating. Add a method to display movie details and whether
 * it is recommended (rating >= 4.0).
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

public class Movie {
    String title;  // movie title
    String genre;  // movie genre
    double rating; // movie rating out of 5

    // Method to check if movie is recommended
    boolean isRecommended() {
        return rating >= 4.0; // recommended when rating is high
    }

    /* Display movie details and recommendation status */
    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Rating: " + rating);
        System.out.println("Recommended: " + (isRecommended() ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        Movie movie = new Movie(); // create Movie object

        movie.title = "Inception";
        movie.genre = "Sci-Fi";
        movie.rating = 4.8;

        movie.displayDetails();
    }
}
