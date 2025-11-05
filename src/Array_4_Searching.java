// // public class Array_4_Searching {
// //     public static void main(String[] args) {
        
// //     }
// // }


// // public class BinarySearchIterative {
// //     public static void main(String[] args) {
// //         int[] arr = {10, 20, 30, 40, 50, 60, 70};
// //         int n = arr.length;
// //         int key = 40;

// //         int index = binarySearch(arr, n, key);

// //         if (index == -1)
// //             System.out.println("Element not found.");
// //         else
// //             System.out.println("Element " + key + " found at index " + index);
// //     }

// //     static int binarySearch(int[] arr, int n, int key) {
// //         int low = 0, high = n - 1;

// //         while (low <= high) {
// //             int mid = (low + high) / 2;

// //             if (arr[mid] == key)
// //                 return mid;
// //             else if (arr[mid] < key)
// //                 low = mid + 1;  // search right half
// //             else
// //                 high = mid - 1; // search left half
// //         }

// //         return -1; // not found
// //     }
// // }


// public class BinarySearchRecursive {
//     public static void main(String[] args) {
//         int[] arr = {5, 10, 15, 20, 25, 30};
//         int n = arr.length;
//         int key = 25;

//         int index = binarySearch(arr, 0, n - 1, key);

//         if (index == -1)
//             System.out.println("Element not found.");
//         else
//             System.out.println("Element " + key + " found at index " + index);
//     }

//     static int binarySearch(int[] arr, int low, int high, int key) {
//         if (low > high)
//             return -1;

//         int mid = (low + high) / 2;

//         if (arr[mid] == key)
//             return mid;
//         else if (arr[mid] < key)
//             return binarySearch(arr, mid + 1, high, key);
//         else
//             return binarySearch(arr, low, mid - 1, key);
//     }
// }


public class FirstLastOccurrence {
    public static void main(String[] args) {
        int[] arr = {2, 4, 10, 10, 10, 18, 20};
        int n = arr.length;
        int key = 10;

        int first = findFirst(arr, n, key);
        int last = findLast(arr, n, key);

        System.out.println("First Occurrence of " + key + ": " + first);
        System.out.println("Last Occurrence of " + key + ": " + last);
    }

    // 🔹 Find First Occurrence
    static int findFirst(int[] arr, int n, int key) {
        int low = 0, high = n - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                result = mid;   // possible first occurrence
                high = mid - 1; // search left half for earlier occurrence
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // 🔹 Find Last Occurrence
    static int findLast(int[] arr, int n, int key) {
        int low = 0, high = n - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                result = mid;   // possible last occurrence
                low = mid + 1;  // search right half for later occurrence
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }
}
