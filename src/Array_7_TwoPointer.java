// What is Two Pointer Technique?

// It’s a strategy where you use two indices (pointers) to solve problems more efficiently than brute force.

// Usually applied on sorted arrays/strings or problems involving pairs/triples.

// Often helps reduce O(n²) problems to O(n).

// Pointers typically move from:

// Start and end (opposite directions), or

// Both from the start (same direction, like sliding window).

// Types of Two Pointer Approaches
// 1. Opposite Direction (Left–Right)

// Common in sorted arrays.

// One pointer starts at beginning (left), one at end (right).

// Move them inward based on a condition.

// 2. Same Direction (Slow–Fast)

// Both pointers start from the left.

// One moves faster (e.g., skipping duplicates, checking window size).

// Used in cycle detection, linked list, or substring problems.

//  first question:- Find if there exists a pair with sum = target.
// public class Array_7_TwoPointer {
//     public static boolean hasPair(int[] arr, int target) {
//         int left = 0, right = arr.length - 1;

//         while (left < right) {
//             int sum = arr[left] + arr[right];
//             if (sum == target) return true;
//             else if (sum < target) left++;   // need bigger sum
//             else right--;                    // need smaller sum
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 4, 7, 11, 15};
//         int target = 15;
//         System.out.println(hasPair(arr, target));
//     }
    
// }


// Problem: Remove duplicates from sorted array using in-place
// public class Array_7_TwoPointer{
//     public static int removeDuplicates(int[] nums) {
//         if (nums.length == 0) return 0;

//         int slow = 0;
//         for (int fast = 1; fast < nums.length; fast++) {
//             if (nums[fast] != nums[slow]) {
//                 slow++;
//                 nums[slow] = nums[fast];
//             }
//         }
//         return slow + 1;
//     }
//     public static void main(String[] args) {
//          int[] nums = {1,1,2,2,3,3,4};
//         int len = removeDuplicates(nums);
//         System.out.println("Length after removing duplicates = " + len);
//     }
// }

//  container with most water leetcode 11
// public class Array_7_TwoPointer {
// public static int maxArea(int[] height) {
//         int left = 0, right = height.length - 1;
//         int maxArea = 0;

//         while (left < right) {
//             int area = Math.min(height[left], height[right]) * (right - left);
//             maxArea = Math.max(maxArea, area);

//             if (height[left] < height[right]) left++;
//             else right--;
//         }
//         return maxArea;
//     }
//     public static void main(String[] args) {
//          int[] height = {1,8,6,2,5,4,8,3,7};
//         System.out.println(maxArea(height)); 
//     }
// }

//  longest palindrome
public class Array_7_TwoPointer{
    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";

        int start = 0, end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            // Expand for odd length palindrome
            int len1 = expandFromCenter(s, i, i);
            // Expand for even length palindrome
            int len2 = expandFromCenter(s, i, i + 1);
            int len = Math.max(len1, len2);

            if (len > end - start) {
                // update start and end index
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private static int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1; // length of palindrome
    }
    public static void main(String[] args) {
         String s1 = "babad";
        String s2 = "cbbd";
        System.out.println(longestPalindrome(s1));
        System.out.println(longestPalindrome(s2));
    }
}