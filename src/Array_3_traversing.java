
import java.util.Arrays;

public class Array_3_traversing {

    // Traversal using For Loop
    public static void traverseForLoop(int arr[]) {
        System.out.print("For Loop Traversal: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Traversal using While Loop
    public static void traverseWhileLoop(int arr[]) {
        System.out.print("While Loop Traversal: ");
        int i = 0;
        while (i < arr.length) {
            System.out.print(arr[i] + " ");
            i++;
        }
        System.out.println();
    }

    // Traversal using Do-While Loop
    public static void traverseDoWhileLoop(int arr[]) {
        System.out.print("Do-While Loop Traversal: ");
        int i = 0;
        if (arr.length > 0) {
            do {
                System.out.print(arr[i] + " ");
                i++;
            } while (i < arr.length);
        }
        System.out.println();
    }

    // Traversal using Enhanced For Loop (For-Each)
    public static void traverseForEachLoop(int arr[]) {
        System.out.print("For-Each Traversal: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Traversal using Streams (Java 8+)
    public static void traverseStreams(int arr[]) {
        System.out.print("Streams Traversal: ");
        Arrays.stream(arr).forEach(e -> System.out.print(e + " "));
        System.out.println();
    }

    // Main Method
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        traverseForLoop(arr);
        traverseWhileLoop(arr);
        traverseDoWhileLoop(arr);
        traverseForEachLoop(arr);
        traverseStreams(arr);
    }
}
