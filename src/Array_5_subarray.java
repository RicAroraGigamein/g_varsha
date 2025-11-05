// Find the count of total subarrays that are present in current array

// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
//         int n = arr.length;
//         int count = 0;  
//         for (int i = 0; i < n; i++) {
//             for (int j = i; j < n; j++) {
//                 count++; 
//             }
//         }
//         System.out.println("Total number of subarrays: " + count);
    
        
//     }
// }


// print all subarrays
// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
//         int n= arr.length;
//         for (int i = 0; i < n; i++) {

//             for (int j = i; j < n; j++) {

//                 System.out.print("[");
//                 for (int k = i; k <= j; k++) {
//                     System.out.print(arr[k]);
//                     if (k < j) System.out.print(", ");
//                 }
//                 System.out.println("]");
//             }
//         }
        
//     }
// }


// Find sum of all subarrays
// public class Array_5_subarray {
//    public static long sumAllSubarraysBrute(int[] arr) {
//         int n = arr.length;
//         long total = 0L;
//         for (int i = 0; i < n; i++) {
//             long currentSum = 0L;
//             for (int j = i; j < n; j++) {
//                 currentSum += arr[j];   
//                 total += currentSum;
//             }
//         }
//         return total;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3};
//         System.out.println("Brute total: " + sumAllSubarraysBrute(arr));
//     }
// }

// // Maximum Subarray Sum (Kadane’s algorithm)
// public class Array_5_subarray {
//         public static int maxSubarraySum(int[] arr) {
//         if (arr == null || arr.length == 0) throw new IllegalArgumentException("Array must be non-empty.");

//         int currentMax = arr[0];
//         int globalMax  = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             currentMax = Math.max(arr[i], currentMax + arr[i]);
//             globalMax  = Math.max(globalMax, currentMax);
//         }
//         return globalMax;
//     }
//     public static void main(String[] args) {
//         int[] arr={-2, 1, -3, 4, -1, 2, 1, -5, 4};
//         System.out.println("Max subarray sum = " + maxSubarraySum(arr));
//     }
// }


// Given an array (which may contain negative and positive numbers),
// find the contiguous subarray that has the maximum sum,
// and print both the sum and the subarray itself.
public class Array_5_subarray {
       public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int currentSum = arr[0];
        int maxSum = arr[0];
        int start = 0;      // temporary start index
        int end = 0;        // final end index of best subarray
        int s = 0;          // start index of current subarray
        for (int i = 1; i < arr.length; i++) {
            // If starting fresh from current element is better
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                s = i; // new start
            } else {
                currentSum += arr[i];
            }
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = s;
                end = i;
            }
        }
        System.out.println("Maximum Subarray Sum = " + maxSum);
        System.out.print("Subarray: [");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);
            if (i < end) System.out.print(", ");
        }
        System.out.println("]");
    }
}


// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
        
//     }
// }





// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
        
//     }
// }







// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
        
//     }
// }





// public class Array_5_subarray {
//     public static void main(String[] args) {
//         int[] arr={1,2,3};
        
//     }
// }