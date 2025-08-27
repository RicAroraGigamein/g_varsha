// // A HashSet is a collection in Java that:

// // Stores unique elements only (no duplicates).

// // Does not maintain insertion order (unlike ArrayList).

// // Uses hashing internally for fast access (add, remove, search = O(1) average).

// // Allows null values (but only one null).

// // Important Features

// // No Duplicates → If you add the same element again, it won’t be stored.

// // Unordered → Elements are not stored in the order you add them.

// // Efficient → Operations like search, insert, delete are fast.

// // Backed by HashMap internally (values stored as keys).

// import java.util.*;

// public class HashSetDemo {
//     public static void main(String[] args) {
//         HashSet<String> set = new HashSet<>();

//         // Adding elements
//         set.add("Apple");
//         set.add("Banana");
//         set.add("Orange");
//         set.add("Apple"); // duplicate, won’t be added

//         System.out.println("HashSet: " + set); // Output order not guaranteed

//         // Check if element exists
//         System.out.println("Contains Banana? " + set.contains("Banana"));

//         // Remove element
//         set.remove("Orange");
//         System.out.println("After removing Orange: " + set);

//         // Size of set
//         System.out.println("Size: " + set.size());

//         // Iterating through HashSet
//         for (String fruit : set) {
//             System.out.println(fruit);
//         }

//         // Clear the set
//         set.clear();
//         System.out.println("Is Empty? " + set.isEmpty());
//     }
// }

// Imagine you are building a university student registration system.

// Students enroll in different courses.

// You want to keep a record of unique student IDs for each course.

// If a student accidentally registers multiple times for the same course, you don’t want duplicates.
import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> courseCS = new HashSet<>();

        // Students registering
        courseCS.add("S101");
        courseCS.add("S102");
        courseCS.add("S103");
        courseCS.add("S101"); // Duplicate entry, ignored

        System.out.println("Registered students in CS: " + courseCS);

        // Checking if a student is registered
        if(courseCS.contains("S102")) {
            System.out.println("Student S102 is already registered.");
        }

        // Removing a student (dropped course)
        courseCS.remove("S103");
        System.out.println("After removal: " + courseCS);
    }
}
