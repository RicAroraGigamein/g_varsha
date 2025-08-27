// magine you’re building a Library Management System.
// You want to map each book’s ISBN (unique key) to its book details (value).

// ISBN → Book Details

// Quickly search for a book using ISBN.

// Add, remove, or update books efficiently.


import java.util.HashMap;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ")";
    }
}

public class HashMapDemo {
    public static void main(String[] args) {
        // Create a HashMap to store books with ISBN as key
        HashMap<String, Book> library = new HashMap<>();

        // Adding books
        library.put("978-0134685991", new Book("Effective Java", "Joshua Bloch", 2018));
        library.put("978-0596009205", new Book("Head First Java", "Kathy Sierra", 2005));
        library.put("978-1617294945", new Book("Spring in Action", "Craig Walls", 2018));

        // Accessing a book by ISBN
        System.out.println("Book with ISBN 978-0134685991: " + library.get("978-0134685991"));

        // Updating a book (replace existing entry)
        library.put("978-0596009205", new Book("Head First Java, 2nd Edition", "Kathy Sierra", 2005));

        // Removing a book
        library.remove("978-1617294945");

        // Checking if a book exists
        if (library.containsKey("978-0134685991")) {
            System.out.println("Book with ISBN 978-0134685991 is available.");
        }

        // Iterating through all books
        System.out.println("\nAll books in library:");
        for (String isbn : library.keySet()) {
            System.out.println(isbn + " => " + library.get(isbn));
        }
    }
}

