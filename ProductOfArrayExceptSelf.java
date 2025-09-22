
// 1. What is Prefix Array?

// A prefix array stores cumulative results (like sum, product, max, etc.) from the start of the array up to a given index.

//  Example:
// Input: arr = [2, 4, 6, 8]
// Prefix Sum Array: [2, 6, 12, 20]
// (Explanation: 2, 2+4=6, 6+6=12, 12+8=20)



// What is Suffix Array?

// A suffix array stores cumulative results (like sum, product, etc.) from the end of the array up to a given index.

//  Example:
// Input: arr = [2, 4, 6, 8]
// Suffix Sum Array: [20, 18, 14, 8]
// (Explanation: 2+4+6+8=20, 4+6+8=18, 6+8=14, 8)


// public class Array_9_prefix_Suffix {
//     public static void main(String[] args) {
//         int[] arr = {2, 4, 6, 8};
//         int n = arr.length;

//         // Prefix Array
//         int[] prefix = new int[n];
//         prefix[0] = arr[0];
//         for (int i = 1; i < n; i++) {
//             prefix[i] = prefix[i - 1] + arr[i];
//         }

//         // Suffix Array
//         int[] suffix = new int[n];
//         suffix[n - 1] = arr[n - 1];
//         for (int i = n - 2; i >= 0; i--) {
//             suffix[i] = suffix[i + 1] + arr[i];
//         }

//         // Print Results
//         System.out.print("Original Array: ");
//         printArray(arr);
//         System.out.print("Prefix Sum Array: ");
//         printArray(prefix);
//         System.out.print("Suffix Sum Array: ");
//         printArray(suffix);
//     }

//     private static void printArray(int[] arr) {
//         for (int num : arr) {
//             System.out.print(num + " ");
//         }
//         System.out.println();
//     }
// }

// Range Sum Query

// Given an array, preprocess it using a prefix sum so you can answer queries like:
// “What is the sum of elements between index L and R?” in O(1) time.

// Example:
// Input: arr = [2, 4, 6, 8, 10], Query: (1, 3)
// Output: 4 + 6 + 8 = 18.

// public class Array_9_prefix_Suffix {

//     // Preprocess: build prefix sum array
//     public static int[] buildPrefixSum(int[] arr) {
//         int n = arr.length;
//         int[] prefix = new int[n];
//         prefix[0] = arr[0];
//         for (int i = 1; i < n; i++) {
//             prefix[i] = prefix[i - 1] + arr[i];
//         }
//         return prefix;
//     }

//     // Query sum between L and R (inclusive)
//     public static int rangeSum(int[] prefix, int L, int R) {
//         if (L == 0) {
//             return prefix[R];
//         } else {
//             return prefix[R] - prefix[L - 1];
//         }
//     }

//     // Main method to test
//     public static void main(String[] args) {
//         int[] arr = {2, 4, 6, 8, 10};
//         int[] prefix = buildPrefixSum(arr);

//         // Example Query: (1, 3) → 4 + 6 + 8 = 18
//         int L = 1, R = 3;
//         System.out.println("Sum from " + L + " to " + R + " = " + rangeSum(prefix, L, R));

//         // Another query (0, 4) → 2+4+6+8+10 = 30
//         System.out.println("Sum from 0 to 4 = " + rangeSum(prefix, 0, 4));
//     }
// }






// Product of Array Except Self (LeetCode 238)

// Use prefix product and suffix product arrays.

// Example:
// Input: [1,2,3,4]
// Output: [24,12,8,6].


public class ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] result = new int[n];

        // Build prefix product
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        // Build suffix product
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        // Final result: prefix[i] * suffix[i]
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * suffix[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] result = productExceptSelf(nums);

        System.out.print("Output: ");
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}
