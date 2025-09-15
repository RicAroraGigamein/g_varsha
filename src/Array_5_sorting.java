
// public class Array_5_sorting {
//     // Method to perform Bubble Sort
//     public static void bubbleSort(int[] arr) {
//         int n = arr.length;
//         boolean swapped;

//         // Outer loop for passes
//         for (int i = 0; i < n - 1; i++) {
//             swapped = false;

//             // Inner loop for comparisons
//             for (int j = 0; j < n - i - 1; j++) {
//                 if (arr[j] > arr[j + 1]) {
//                     // Swap arr[j] and arr[j+1]
//                     int temp = arr[j];
//                     arr[j] = arr[j + 1];
//                     arr[j + 1] = temp;

//                     swapped = true;
//                 }
//             }

//             // If no two elements were swapped → array is sorted
//             if (!swapped) break;
//         }
//     }

//     // Helper method to print the array
//     public static void printArray(int[] arr) {
//         for (int num : arr) {
//             System.out.print(num + " ");
//         }
//         System.out.println();
//     }

//     // Main method
//     public static void main(String[] args) {
//         int[] arr = {64, 34, 25, 12, 22, 11, 90};

//         System.out.println("Unsorted array:");
//         printArray(arr);

//         bubbleSort(arr);
// // 
//         System.out.println("Sorted array:");
//         printArray(arr);
//     }
// }


// selection sort

// public class Array_5_sorting {
//     public static void selectionSort(int[] arr) {
//         int n = arr.length;
//         for (int i = 0; i < n - 1; i++) {
//             int minIndex = i;
//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] < arr[minIndex]) {
//                     minIndex = j;
//                 }
//             }
//             int temp = arr[minIndex];
//             arr[minIndex] = arr[i];
//             arr[i] = temp;
//         }
//     }

//     public static void printArray(int[] arr) {
//         for (int num : arr) {
//             System.out.print(num + " ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         int[] arr = {64, 25, 12, 22, 11};
//         System.out.println("Unsorted array:");
//         printArray(arr);
//         selectionSort(arr);
//         System.out.println("Sorted array:");
//         printArray(arr);
//     }
// }

// insertion sort
public class Array_5_sorting {
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};
        System.out.println("Unsorted array:");
        printArray(arr);
        insertionSort(arr);
        System.out.println("Sorted array:");
        printArray(arr);
    }
}

