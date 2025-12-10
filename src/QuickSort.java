// // // public class Array_Sorting {
// // //     public static void main(String[] args) {
// // //         int[] arr = {64, 25, 12, 22, 11};

// // //         for (int i = 0; i < arr.length - 1; i++) {
// // //             int minIndex = i;

// // //             // Find the minimum element in remaining array
// // //             for (int j = i + 1; j < arr.length; j++) {
// // //                 if (arr[j] < arr[minIndex]) {
// // //                     minIndex = j;
// // //                 }
// // //             }

// // //             // Swap the found minimum with the first element
// // //             int temp = arr[minIndex];
// // //             arr[minIndex] = arr[i];
// // //             arr[i] = temp;
// // //         }

// // //         // Print sorted array
// // //         for (int x : arr) {
// // //             System.out.print(x + " ");
// // //         }
// // //     }
// // // }



// // // insertion Sort
// // public class InsertionSort {
// //     public static void main(String[] args) {
// //         int[] arr = {12, 11, 13, 5, 6};

// //         for (int i = 1; i < arr.length; i++) {
// //             int key = arr[i];
// //             int j = i - 1;

// //             // Move elements greater than key
// //             while (j >= 0 && arr[j] > key) {
// //                 arr[j + 1] = arr[j];
// //                 j--;
// //             }

// //             // Insert key in correct position
// //             arr[j + 1] = key;
// //         }

// //         // Print sorted array
// //         for (int x : arr) {
// //             System.out.print(x + " ");
// //         }
// //     }
// // }




// public class MergeSort {

//     // Function to merge two sorted halves
//     public static void merge(int[] arr, int left, int mid, int right) {
//         int n1 = mid - left + 1;
//         int n2 = right - mid;

//         int[] L = new int[n1];
//         int[] R = new int[n2];

//         // Copy data to temp arrays
//         for (int i = 0; i < n1; ++i)
//             L[i] = arr[left + i];
//         for (int j = 0; j < n2; ++j)
//             R[j] = arr[mid + 1 + j];

//         int i = 0, j = 0, k = left;

//         // Merge the two arrays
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

//         // Copy remaining elements
//         while (i < n1) {
//             arr[k] = L[i];
//             i++;
//             k++;
//         }
//         while (j < n2) {
//             arr[k] = R[j];
//             j++;
//             k++;
//         }
//     }
//     // Main merge sort function
//     public static void mergeSort(int[] arr, int left, int right) {
//         if (left < right) {
//             int mid = (left + right) / 2;

//             mergeSort(arr, left, mid);       // Sort left half
//             mergeSort(arr, mid + 1, right);  // Sort right half
//             merge(arr, left, mid, right);    // Merge
//         }
//     }

//     // Driver Code
//     public static void main(String[] args) {
//         int[] arr = { 12, 11, 13, 5, 6, 7 };

//         mergeSort(arr, 0, arr.length - 1);

//         for (int x : arr) {
//             System.out.print(x + " ");
//         }
//     }
// }



public class QuickSort {

    // Function to partition the array
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];  // pivot as last element
        int i = low - 1;        // index of smaller element

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // place pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // pivot index
    }

    // Main quick sort function
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high); // pivot index

            quickSort(arr, low, pi - 1);  // left side
            quickSort(arr, pi + 1, high); // right side
        }
    }

    // Driver code
    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5};

        quickSort(arr, 0, arr.length - 1);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
