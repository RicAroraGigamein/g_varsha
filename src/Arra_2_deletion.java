public class Arra_2_deletion {

    // Delete at end
    public static int deleteAtEnd(int arr[], int n) {
        if (n <= 0) {
            System.out.println("Array is empty, cannot delete");
            return n;
        }
        // just reduce size (last element is ignored)
        return (n - 1);
    }

    // Delete at start (index 0)
    public static int deleteAtStart(int arr[], int n) {
        if (n <= 0) {
            System.out.println("Array is empty, cannot delete");
            return n;
        }
        // shift elements left
        for (int i = 1; i < n; i++) {
            arr[i - 1] = arr[i];
        }
        return (n - 1);
    }

    // Delete at given position (pos: 0-based index)
    public static int deleteAtPosition(int arr[], int n, int pos) {
        if (n <= 0) {
            System.out.println("Array is empty, cannot delete");
            return n;
        }
        if (pos < 0 || pos >= n) {
            System.out.println("Invalid position");
            return n;
        }
        // shift left from pos
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        return (n - 1);
    }

    // Utility to print array
    public static void printArray(int arr[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main
    public static void main(String[] args) {
        int capacity = 10;
        int arr[] = new int[capacity];
        int n = 0;

        // Insert manually for testing
        arr[n++] = 5;
        arr[n++] = 10;
        arr[n++] = 15;
        arr[n++] = 20;
        arr[n++] = 25;
        System.out.print("Initial array: ");
        printArray(arr, n);

        // Delete at end
        n = deleteAtEnd(arr, n);
        System.out.print("After deleting at end: ");
        printArray(arr, n);

        // Delete at start
        n = deleteAtStart(arr, n);
        System.out.print("After deleting at start: ");
        printArray(arr, n);

        // Delete at position
        n = deleteAtPosition(arr, n, 1);  // delete element at index 1
        System.out.print("After deleting at position 1: ");
        printArray(arr, n);
    }
}
