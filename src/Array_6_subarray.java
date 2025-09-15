// public class Array_6_subarray {
//     public static void main(String[] args) {
        
//     }
// }

// public class SubarrayExample {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3};
//         int n = arr.length;

//         // Outer loop for start index
//         for (int i = 0; i < n; i++) {
//             // Inner loop for end index
//             for (int j = i; j < n; j++) {
//                 // Print subarray from i to j
//                 for (int k = i; k <= j; k++) {
//                     System.out.print(arr[k] + " ");
//                 }
//                 System.out.println();
//             }
//         }
//     }
// }

// Maximum Subarray Sum (Kadane’s Algorithm)
public class Array_6_subarray{
    public static int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
                System.out.println("Maximum Subarray Sum: " + maxSubArray(arr));

    }
}
