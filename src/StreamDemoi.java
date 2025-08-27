import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamDemoi {
    public static void main(String[] args) {
        // List<String> names = Arrays.asList("Richa", "Arora", "Amit", "Rohit",
        // "Rohan");

        // names.stream()
        // .filter(name -> name.startsWith("R")) // keep only names starting with R
        // .map(String::toUpperCase) // convert to uppercase
        // .sorted() // sort alphabetically
        // .forEach(System.out::println);

        // without streams
        // List<String> names = Arrays.asList("Richa", "Arora", "Amit", "Rohit",
        // "Rohan");

        // // Step 1: Filter names starting with "R"
        // List<String> filtered = new ArrayList<>();
        // for (String name : names) {
        // if (name.startsWith("R")) {
        // filtered.add(name.toUpperCase()); // Step 2: convert to uppercase here itself
        // }
        // }

        // // Step 3: Sort the list alphabetically
        // Collections.sort(filtered);

        // // Step 4: Print each element
        // for (String name : filtered) {
        // System.out.println(name);
        // }

        // terminal operations
        // List<Integer> nums = Arrays.asList(2, 4, 6, 8, 10);
        // int sum = nums.stream()
        // .reduce(0, (a, b) -> a + b); // sum all numbers
        // System.out.println("Sum: " + sum);
        // stream() → Work is done in a single thread (sequential).
        //     It goes like this:
        //     Start at 0
        //     0+2 = 2
        //     2+4 = 6
        //     6+6 = 12
        //     12+8 = 20
        //     20+10 = 30
        // Advantage: Simple, predictable, no overhead.
        // Disadvantage: Slower for very large datasets compared to parallel.

        //  parralel straems
        // List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        // int sum = nums.parallelStream()
        //         .reduce(0, Integer::sum);
        // System.out.println("Parallel Sum: " + sum);


//         parallelStream() → The work (summing numbers) is divided into multiple threads behind the scenes.
            // Think of it like:
            // One worker adds (1+2+3+4+5)
            // Another worker adds (6+7+8+9+10)
            // Then results are combined → 55
            // Advantage: Faster when dealing with HUGE lists (e.g., millions of numbers) because multiple CPU cores help.
            // Disadvantage: Slower for very large datasets compared to parallel.
//             Easy Analogy:

//             stream() = One cashier in a supermarket → Each customer waits in line.

//             parallelStream() = Multiple cashiers → Customers are split among them.
    //             If the line is long (big dataset), multiple cashiers save time.
    //             If only 5 customers (small dataset), opening many cashiers is a waste.
}
                }
