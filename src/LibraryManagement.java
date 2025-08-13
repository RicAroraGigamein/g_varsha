// Interface for borrowable items
// We’ll make a "Library Management System" as an example.
// In this system, strings will be used for names/titles, arrays for collections, inheritance for shared base classes, method overloading for different search functions, overriding for specific behaviors, encapsulation for secure data access, interfaces for defining behaviors, abstract classes for partial implementations, and final, static, and finalize() for special rules.

// Scenario Overview
// We’re building a library system where:

// Books and Magazines are both LibraryItems.

// Items are stored in arrays.

// We can search by different parameters (overloading).

// Different item types override how they display info.

// Access to internal data is encapsulated.

// Interface Borrowable defines borrowing behavior.

// Abstract class LibraryItem partially implements common behavior.

// final and static control constants and prevent unwanted inheritance.

// finalize() cleans up before garbage collection.
interface Borrowable {
    void borrowItem(String borrowerName);
    void returnItem();
}

// Abstract class for all library items
abstract class LibraryItem {
    private String title; // encapsulation
    private String author;
    private boolean isBorrowed;

    // Final constant
    public static final int MAX_BORROW_DAYS = 14;

    public LibraryItem(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    // Getters (Encapsulation)
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void displayInfo();

    // Final method (cannot be overridden)
    public final void libraryRules() {
        System.out.println("All items must be returned within " + MAX_BORROW_DAYS + " days.");
    }

    // finalize method
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Cleaning up resources for: " + title);
        super.finalize();
    }
}

// Book class extending LibraryItem and implementing Borrowable
class Book extends LibraryItem implements Borrowable {
    private String genre;

    public Book(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

    // Overriding displayInfo
    @Override
    public void displayInfo() {
        System.out.println("Book: " + getTitle() + " by " + getAuthor() + " | Genre: " + genre);
    }

    // Implementing Borrowable methods
    @Override
    public void borrowItem(String borrowerName) {
        if (!isBorrowed()) {
            setBorrowed(true);
            System.out.println(borrowerName + " borrowed the book: " + getTitle());
        } else {
            System.out.println("Book already borrowed!");
        }
    }

    @Override
    public void returnItem() {
        setBorrowed(false);
        System.out.println("Book returned: " + getTitle());
    }
}

// Magazine class extending LibraryItem and implementing Borrowable
class Magazine extends LibraryItem implements Borrowable {
    private int issueNumber;

    public Magazine(String title, String author, int issueNumber) {
        super(title, author);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("Magazine: " + getTitle() + " | Issue: " + issueNumber);
    }

    @Override
    public void borrowItem(String borrowerName) {
        if (!isBorrowed()) {
            setBorrowed(true);
            System.out.println(borrowerName + " borrowed the magazine: " + getTitle());
        } else {
            System.out.println("Magazine already borrowed!");
        }
    }

    @Override
    public void returnItem() {
        setBorrowed(false);
        System.out.println("Magazine returned: " + getTitle());
    }
}

// Library class to store items and provide overloaded search methods
class Library {
    private LibraryItem[] items; // Array to store items
    private int count;

    public Library(int size) {
        items = new LibraryItem[size];
        count = 0;
    }

    public void addItem(LibraryItem item) {
        if (count < items.length) {
            items[count++] = item;
        }
    }

    // Overloaded search methods
    public void search(String title) {
        System.out.println("Searching for title: " + title);
        for (LibraryItem item : items) {
            if (item != null && item.getTitle().equalsIgnoreCase(title)) {
                item.displayInfo();
                return;
            }
        }
        System.out.println("No item found with title: " + title);
    }

    public void search(String author, boolean searchByAuthor) {
        if (searchByAuthor) {
            System.out.println("Searching for author: " + author);
            for (LibraryItem item : items) {
                if (item != null && item.getAuthor().equalsIgnoreCase(author)) {
                    item.displayInfo();
                }
            }
        }
    }
}

// Main class to run the example
public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library(5);

        Book b1 = new Book("The Alchemist", "Paulo Coelho", "Fiction");
        Book b2 = new Book("Clean Code", "Robert C. Martin", "Programming");
        Magazine m1 = new Magazine("National Geographic", "Various", 202);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(m1);

        // Display rules
        b1.libraryRules();

        // Borrow and return
        b1.borrowItem("Alice");
        b1.returnItem();

        // Search
        library.search("Clean Code");
        library.search("Paulo Coelho", true);
    }
}
