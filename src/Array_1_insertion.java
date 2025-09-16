
public class Array_1_insertion {
// nvdbn
    // Insert at end
    public static int insertAtEnd(int arr[], int n, int x, int capacity) {
        if (n >= capacity) {
            System.out.println("Array is full, cannot insert");
            return n;
        }
        arr[n] = x; // insert at the last
        return (n + 1); // new size
    }

    // Insert at start (index 0)
    public static int insertAtStart(int arr[], int n, int x, int capacity) {
        if (n >= capacity) {
            System.out.println("Array is full, cannot insert");
            return n;
        }
        // shift elements to right
        for (int i = n - 1; i >= 0; i--) {
            arr[i + 1] = arr[i];
        }
        arr[0] = x; // place element at start
        return (n + 1);
    }

    // Insert at given position (pos: 0-based index)
    public static int insertAtPosition(int arr[], int n, int x, int pos, int capacity) {
        if (n >= capacity) {
            System.out.println("Array is full, cannot insert");
            return n;
        }
        if (pos < 0 || pos > n) {
            System.out.println("Invalid position");
            return n;
        }
        // shift elements
        for (int i = n - 1; i >= pos; i--) {
            arr[i + 1] = arr[i];
        }
        arr[pos] = x;
        return (n + 1);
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

        // Insert at end
        n = insertAtEnd(arr, n, 10, capacity);
        n = insertAtEnd(arr, n, 20, capacity);
        n = insertAtEnd(arr, n, 30, capacity);
        System.out.print("After inserting at end: ");
        printArray(arr, n);

        // Insert at start
        n = insertAtStart(arr, n, 5, capacity);
        System.out.print("After inserting at start: ");
        printArray(arr, n);

        // Insert at position
        n = insertAtPosition(arr, n, 15, 2, capacity);
        System.out.print("After inserting at position 2: ");
        printArray(arr, n);
    }
}
