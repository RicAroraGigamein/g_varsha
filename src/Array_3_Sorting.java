
// // // public class Array_3_Sorting {

// // //     public static void bubbleSort(int[] arr) {
// // //         int n = arr.length;
        
// // //         // Outer loop for passes
// // //         for (int i = 0; i < n - 1; i++) {
            
// // //             // Inner loop for comparisons
// // //             for (int j = 0; j < n - 1 - i; j++) {
                
// // //                 if (arr[j] > arr[j + 1]) {   // Change > to < for descending
// // //                     // Swap
// // //                     int temp = arr[j];
// // //                     arr[j] = arr[j + 1];
// // //                     arr[j + 1] = temp;
// // //                 }
// // //             }
// // //         }
// // //     }
// // //     public static void main(String[] args) {
// // //         int[] arr = {5, 1, 4, 2, 8};
        
// // //         bubbleSort(arr);
        
// // //         // Print sorted array
// // //         for (int x : arr) {
// // //             System.out.print(x + " ");
// // //         }
// // //     }
// // // }


// // public class Array_3_Sorting {

// //     public static void insertionSort(int[] arr) {
// //         int n = arr.length;
        
// //         for (int i = 1; i < n; i++) {
// //             int key = arr[i];       // Current element to insert
// //             int j = i - 1;
            
// //             // Shift elements greater than key to the right
// //             while (j >= 0 && arr[j] > key) {
// //                 arr[j + 1] = arr[j];
// //                 j--;
// //             }
            
// //             // Place key in its correct position
// //             arr[j + 1] = key;
// //         }
// //     }

// //     public static void main(String[] args) {
// //         int[] arr = {5, 2, 9, 1, 5, 6};
        
// //         insertionSort(arr);
        
// //         // Print sorted array
// //         for (int x : arr) {
// //             System.out.print(x + " ");
// //         }
// //     }
// // }



// public class Array_3_Sorting {

//     // Main merge sort function
//     public static void mergeSort(int[] arr, int left, int right) {
//         if (left < right) {
//             // Find the middle point
//             int mid = left + (right - left) / 2;

//             // Recursively sort first and second halves
//             mergeSort(arr, left, mid);
//             mergeSort(arr, mid + 1, right);

//             // Merge the sorted halves
//             merge(arr, left, mid, right);
//         }
//     }

//     // Merge function
//     public static void merge(int[] arr, int left, int mid, int right) {
//         // Find sizes of two subarrays
//         int n1 = mid - left + 1;
//         int n2 = right - mid;

//         // Create temporary arrays
//         int[] L = new int[n1];
//         int[] R = new int[n2];

//         // Copy data to temp arrays
//         for (int i = 0; i < n1; i++)
//             L[i] = arr[left + i];
//         for (int j = 0; j < n2; j++)
//             R[j] = arr[mid + 1 + j];

//         // Merge the temp arrays

//         int i = 0, j = 0;
//         int k = left;

//         while (i < n1 && j < n2) {
//             if (L[i] <= R[j]) {
//                 arr[k] = L[i];
//                 i++;
//             } else {
//                 arr[k] = R[j];
//                 j++;
//             }
//             k++;
//         }

//         // Copy remaining elements of L[]
//         while (i < n1) {
//             arr[k] = L[i];
//             i++;
//             k++;
//         }

//         // Copy remaining elements of R[]
//         while (j < n2) {
//             arr[k] = R[j];
//             j++;
//             k++;
//         }
//     }

//     // Utility function to print array
//     public static void printArray(int[] arr) {
//         for (int value : arr)
//             System.out.print(value + " ");
//         System.out.println();
//     }

//     // Main function
//     public static void main(String[] args) {
//         int[] arr = {8, 3, 4, 12, 5, 6};

//         System.out.println("Original array:");
//         printArray(arr);

//         mergeSort(arr, 0, arr.length - 1);

//         System.out.println("Sorted array:");
//         printArray(arr);
//     }
// }





public class QuickSort {

    // Function to perform quicksort
    public static void quickSort(int[] arr, int low, int high) {
       7
            // Partition the array and get pivot index
            int pivotIndex = partition(arr, low, high);

            // Recursively sort elements before and after partition
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // Function to partition the array
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];  // choose last element as pivot
        int i = low - 1;        // place for smaller element

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot in its correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // return pivot index
    }

    // Utility function to print array
    public static void printArray(int[] arr) {
        for (int num : arr)
            System.out.print(num + " ");
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 7, 0, 10, 2};
        System.out.println("Original array:");
        printArray(arr);

        quickSort(arr, 0, arr.length - 1);

        System.out.println("Sorted array:");
        printArray(arr);
    }
}

