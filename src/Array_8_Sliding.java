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
// import java.util.*;

// public class Array_8_Sliding {
    
//     public static void firstNegativeInWindow(int[] arr, int k) {
//         int n = arr.length;
//         Deque<Integer> dq = new LinkedList<>(); // store indexes of negative numbers

//         // Process first window
//         for (int i = 0; i < k; i++) {
//             if (arr[i] < 0) {
//                 dq.addLast(i);
//             }
//         }

//         // Process the rest of the array
//         for (int i = k; i <= n; i++) {
//             // Print answer for the previous window
//             if (!dq.isEmpty()) {
//                 System.out.print(arr[dq.peek()] + " ");
//             } else {
//                 System.out.print(0 + " ");
//             }

//             // Remove elements that are out of this window
//             while (!dq.isEmpty() && dq.peek() <= i - k) {
//                 dq.pollFirst();
//             }

//             // Add current element (only if within bounds)
//             if (i < n && arr[i] < 0) {
//                 dq.addLast(i);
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

// Longest substring without repeating characters

// Input: "abcabcbb"

// Output: 3 → "abc".

// import java.util.*;

// public class LongestSubstringNoRepeat {

//     public static int lengthOfLongestSubstring(String s) {
//         int n = s.length();
//         Set<Character> set = new HashSet<>();
//         int left = 0, maxLen = 0;

//         for (int right = 0; right < n; right++) {
//             // If duplicate, shrink from left
//             while (set.contains(s.charAt(right))) {
//                 set.remove(s.charAt(left));
//                 left++;
//             }
//             // Add current character
//             set.add(s.charAt(right));
//             // Update max length
//             maxLen = Math.max(maxLen, right - left + 1);
//         }

//         return maxLen;
//     }

//     public static void main(String[] args) {
//         String input = "abcabcbb";
//         int result = lengthOfLongestSubstring(input);
//         System.out.println("Longest substring without repeating characters length: " + result);
//     }
// }


//  brute force approach for above
public class Array_8_Sliding {

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int[] lastSeen = new int[256]; // store last seen index of each char
        for (int i = 0; i < 256; i++) {
            lastSeen[i] = -1; // initialize as not seen
        }

        int left = 0, maxLen = 0;

        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);

            // If this char was seen in current window → move left
            if (lastSeen[c] >= left) {
                left = lastSeen[c] + 1;
            }

            // Update last seen index
            lastSeen[c] = right;

            // Update max length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String input = "abcabcbb";
        int result = lengthOfLongestSubstring(input);
        System.out.println("Longest substring without repeating characters length: " + result);
    }
}
