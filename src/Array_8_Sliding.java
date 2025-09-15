// public class Array_8_Sliding {
//     public static int maxSumSubarray(int[] arr, int k) {
//         int n = arr.length;
//         if (n < k) {
//             System.out.println("Window size is greater than array length!");
//             return -1;
//         }

//         // Step 1: Compute sum of first window
//         int windowSum = 0;
//         for (int i = 0; i < k; i++) {
//             windowSum += arr[i];
//         }

//         int maxSum = windowSum;

//         // Step 2: Slide the window
//         for (int i = k; i < n; i++) {
//             // Remove element going out of window & add new element
//             windowSum += arr[i] - arr[i - k];
//             maxSum = Math.max(maxSum, windowSum);
//         }

//         return maxSum;
//     }
//     public static void main(String[] args) {
//                 int[] arr = {2, 1, 5, 1, 3, 2};
//         int k = 3;

//         int result = maxSumSubarray(arr, k);
//         System.out.println("Maximum sum of subarray of size " + k + " = " + result);
//     }
// }



// First negative number in every window of size k
// Input: [12, -1, -7, 8, -15, 30, 16, 28], k = 3
// Output: [-1, -1, -7, -15, -15, 0] (where 0 means no negative).
// import java.util.*;

// public class FirstNegativeInWindow {
    
//     public static List<Integer> firstNegativeInWindow(int[] arr, int k) {
//         List<Integer> result = new ArrayList<>();
//         Deque<Integer> dq = new LinkedList<>(); // stores indexes of negative numbers
        
//         int n = arr.length;
        
//         // Process first window
//         for (int i = 0; i < k; i++) {
//             if (arr[i] < 0) {
//                 dq.add(i);
//             }
//         }
        
//         // Process rest of the windows
//         for (int i = k; i <= n; i++) {
//             // Add answer for previous window
//             if (!dq.isEmpty()) {
//                 result.add(arr[dq.peek()]);
//             } else {
//                 result.add(0); // no negative number in window
//             }
            
//             // Remove elements out of this window
//             while (!dq.isEmpty() && dq.peek() <= i - k) {
//                 dq.poll();
//             }
            
//             // Add current element (only if still within bounds)
//             if (i < n && arr[i] < 0) {
//                 dq.add(i);
//             }
//         }
        
//         return result;
//     }
    
//     public static void main(String[] args) {
//         int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
//         int k = 3;
        
//         List<Integer> ans = firstNegativeInWindow(arr, k);
        
//         System.out.println("Output: " + ans);
//     }
// }


// using brute force
// public class Array_8_Sliding {

//     public static void firstNegativeInWindow(int[] arr, int k) {
//         int n = arr.length;

//         for (int i = 0; i <= n - k; i++) {
//             boolean found = false;

//             // Check the window from i to i+k-1
//             for (int j = i; j < i + k; j++) {
//                 if (arr[j] < 0) {
//                     System.out.print(arr[j] + " ");
//                     found = true;
//                     break; // stop at the first negative
//                 }
//             }

//             // If no negative number found
//             if (!found) {
//                 System.out.print(0 + " ");
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
//         int k = 3;

//         System.out.print("Output: ");
//         firstNegativeInWindow(arr, k);
//     }
// }



// another tird way
import java.util.*;

public class Array_8_Sliding {
    
    public static void firstNegativeInWindow(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> dq = new LinkedList<>(); // store indexes of negative numbers

        // Process first window
        for (int i = 0; i < k; i++) {
            if (arr[i] < 0) {
                dq.addLast(i);
            }
        }

        // Process the rest of the array
        for (int i = k; i <= n; i++) {
            // Print answer for the previous window
            if (!dq.isEmpty()) {
                System.out.print(arr[dq.peek()] + " ");
            } else {
                System.out.print(0 + " ");
            }

            // Remove elements that are out of this window
            while (!dq.isEmpty() && dq.peek() <= i - k) {
                dq.pollFirst();
            }

            // Add current element (only if within bounds)
            if (i < n && arr[i] < 0) {
                dq.addLast(i);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        System.out.print("Output: ");
        firstNegativeInWindow(arr, k);
    }
}
