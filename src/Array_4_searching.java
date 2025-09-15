
import java.util.Arrays;

public class Array_4_searching {

    // Traversal using For Loop
    public static void traverseForLoop(int arr[]) {
        System.out.print("For Loop Traversal: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Linear Search
    public static int linearSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // return index if found
            }
        }
        return -1; // not found
    }

    // Binary Search (Iterative)
    public static int binarySearchIterative(int arr[], int key) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // avoid overflow
            if (arr[mid] == key) {
                return mid; 
            }
            if (arr[mid] < key) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }
        return -1; // not found
    }

    // Binary Search (Recursive)
    public static int binarySearchRecursive(int arr[], int left, int right, int key) {
        if (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                return binarySearchRecursive(arr, mid + 1, right, key);
            } else {
                return binarySearchRecursive(arr, left, mid - 1, key);
            }
        }
        return -1; // not found
    }

    // Main Method
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        // Traversal
        traverseForLoop(arr);

        // Linear Search
        int key1 = 30;
        int result1 = linearSearch(arr, key1);
        System.out.println("Linear Search: Element " + key1 + " found at index " + result1);

        // Binary Search (Iterative)
        int key2 = 40;
        int result2 = binarySearchIterative(arr, key2);
        System.out.println("Binary Search (Iterative): Element " + key2 + " found at index " + result2);

        // Binary Search (Recursive)
        int key3 = 20;
        int result3 = binarySearchRecursive(arr, 0, arr.length - 1, key3);
        System.out.println("Binary Search (Recursive): Element " + key3 + " found at index " + result3);
    }
}
