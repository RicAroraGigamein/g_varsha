1) Basic Pattern Problems  
    Traversal Patterns:
        Print all elements of the array.
        Print the array in reverse order.
        Find the minimum or maximum element in the array.
        Find the sum of all elements in the array.
        Find the average of all elements in the array.
Searching Patterns:

        Linear search (iterative) for a specific value in the array.
        Binary search (recursive or iterative) for a sorted array (efficient for large arrays).
Sorting Patterns:

        Selection sort (in-place, O(n^2) time complexity).
        Bubble sort (in-place, O(n^2) time complexity).
        Insertion sort (in-place, O(n^2) time complexity for random data, but can be efficient for nearly sorted arrays).
        Merge sort (divide-and-conquer, O(n log n) time complexity, but requires extra space).
        Quick sort (divide-and-conquer, O(n log n) average time complexity, but can have O(n^2) worst-case time complexity).
        Heap sort (using a heap data structure, O(n log n) time complexity).
        Radix  Sort
        Bucket Sort
Subarray Patterns:
        Find the maximum subarray sum (Kadane's algorithm).
        Find all subarrays with a given sum.
        Find the longest subarray with a given sum.
        Find all contiguous subarrays that add up to a given sum.
Two-Pointer Patterns:
        Find the pair with the given sum (two-pointer approach for sorted arrays).
        Remove duplicates from a sorted array (two-pointer approach).
        Find the longest substring without repeating characters (sliding window technique).
Prefix Sum/Suffix Sum Patterns:
        Find the range sum query (efficiently calculate the sum of elements within a specific range).
        Find the maximum subarray sum (using prefix sum).
        Count the number of occurrences of a given element in a sorted array with positive differences (using prefix sum).
    Hashing Patterns:
        Find the frequency of elements in an array (using a hash table for efficient lookups).
        Check if two arrays have the same set of elements (using hashing for faster set comparisons).

Other Patterns:
    Rotate an array by d elements (left or right rotation).
    Find the equilibrium index (the index where the sum of elements on the left is equal to the sum of elements on the right).
    Find the missing number in an array (given an array containing n numbers from 1 to n+1, find the missing number).
    Find the first repeating element in an array (efficiently using hashing or other techniques).
    Find the maximum product subarray (considering both positive and negative numbers).
 2) Understanding of pattern problems of Array and how to identify that which question belong to which pattern
Subarray Pattern Problems
        Definition: Subarray pattern problems involve finding, analyzing, or manipulating contiguous segments (subarrays) of an array. These problems are common in algorithmic challenges and can be approached using various techniques, depending on the specific requirements of the problem.

        Identification:

        Contiguous Segments: The problem explicitly or implicitly requires dealing with contiguous parts of the array.
        Sum/Product/Average: The problem asks for calculations like sum, product, or average within a subarray.
        Length Constraints: The problem involves constraints related to the length of the subarray.
        Examples:

        Maximum sum subarray.
        Minimum size subarray with a given sum.
        Longest subarray with equal numbers of certain elements.
b) Sliding Window Pattern Problems
        Definition: The sliding window pattern is used to perform operations on a contiguous subset of data. It involves creating a window of a fixed or variable size that slides over the array, enabling efficient computation without repeatedly traversing the entire array.

        Identification:

        Fixed or Variable Size Window: The problem mentions a fixed size for the subarray or asks for optimization based on a variable window size.
        Efficiency Requirements: The problem requires optimizing the solution to avoid repeated computations, suggesting a need for a sliding approach.
        Examples:
        Finding the maximum sum of a subarray of size k.
        Longest substring with exactly k distinct characters.
        Smallest subarray with a sum greater than or equal to a given value.
c) Two Pointers Pattern Problems
        Definition: The two pointers pattern involves using two pointers to traverse the array from different directions. This approach is particularly useful for solving problems involving sorted arrays or those that need to find pairs of elements that satisfy certain conditions.

        Identification:

        Pair/Subset Problems: The problem involves finding pairs, triplets, or subsets of elements.
        Sorted Arrays: The array is sorted, or sorting the array can simplify the problem.
        Directional Traversal: The solution involves moving pointers from the start and end towards the center or adjusting pointers based on conditions.
        Examples:

        Finding pairs in an array that sum to a specific target.
        Removing duplicates from a sorted array.
        Trapping rainwater problem.
d) Prefix Sum/Suffix Sum Patterns
        Definition: The prefix sum pattern involves creating an auxiliary array (prefix sum array) that stores the cumulative sum of elements up to each index. Similarly, the suffix sum pattern involves creating a suffix sum array that stores cumulative sums from the end of the array to each index. These patterns help in efficiently calculating the sum of any subarray or answering range queries.

        Identification:

        Range Queries: The problem involves multiple queries about the sum of elements in specific ranges.
        Cumulative Calculations: The problem asks for calculations that can benefit from precomputed cumulative sums, such as finding subarray sums quickly.
        Examples:

        Range sum query.
        Find the subarray with the given sum.
        Count subarrays with sum divisible by k.
### How to Identify the Pattern for a Particular Question
1. Subarray Pattern:

Look for keywords like "contiguous subarray", "segment", "window".
Check if the problem involves finding or optimizing some property of contiguous parts of the array.
2. Sliding Window Pattern:

Identify if the problem involves a fixed or variable window size for subarrays.
Look for efficiency requirements that suggest avoiding repeated traversals of the array.
3. Two Pointers Pattern:

Check if the problem involves finding pairs, triplets, or subsets.
Look for sorted arrays or problems that can benefit from sorting and moving pointers based on conditions.
4. Prefix Sum/Suffix Sum Pattern:

Identify problems that involve multiple range sum queries or cumulative sum calculations.
Look for optimization needs that suggest precomputing cumulative sums to answer queries efficiently.
Example Elaboration for Each Pattern

EXAMPLES

1. Subarray Pattern Example:

    Problem: Find the maximum sum subarray.
    Identification: The problem asks for the maximum sum of a contiguous segment, indicating a subarray pattern.
    Approach: Use Kadane’s Algorithm to find the maximum sum subarray in linear time.
2. Sliding Window Pattern Example:

    Problem: Find the maximum sum of a subarray of size k.
    Identification: The problem specifies a fixed subarray size and asks for the maximum sum, indicating a sliding window pattern.
    Approach: Use a sliding window to keep track of the sum of the current subarray of size k and update the maximum sum as the window slides.
3. Two Pointers Pattern Example:

    Problem: Find all pairs in an array that sum to a specific target.
    Identification: The problem involves finding pairs, and sorting the array can simplify the solution, indicating a two pointers pattern.
    Approach: Sort the array and use two pointers, one at the start and one at the end, to find pairs that sum to the target.
4. Prefix Sum Pattern Example:

    Problem: Range sum query.
    Identification: The problem involves multiple queries about the sum of elements in specific ranges, indicating a prefix sum pattern.
    Approach: Create a prefix sum array to store cumulative sums up to each index and use it to answer range sum queries efficiently.

3) Intermediate Pattern Problems 

Here's an elaboration of the example questions for each subarray pattern to help understand the types of problems and how to approach them.

1. Fixed Size Sliding Window
1. Maximum Sum of Subarray of Size k
Problem: Given an array of integers and a number k, find the maximum sum of any contiguous subarray of size k.
Example: arr = [1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4
Solution: The subarray [2, 10, 23, 3] has the maximum sum of 38.
2. Minimum Sum of Subarray of Size k
Problem: Given an array of integers and a number k, find the minimum sum of any contiguous subarray of size k.
Example: arr = [1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4
Solution: The subarray [3, 1, 0, 20] has the minimum sum of 24.
3. Maximum Average Subarray of Size k
Problem: Given an array of integers and a number k, find the contiguous subarray of size k that has the maximum average.
Example: arr = [1, 12, -5, -6, 50, 3], k = 4
Solution: The subarray [12, -5, -6, 50] has the maximum average of 12.75.
4. Maximum Product of Subarray of Size k
Problem: Given an array of integers and a number k, find the contiguous subarray of size k that has the maximum product.
Example: arr = [10, 5, 2, 6], k = 2
Solution: The subarray [10, 5] has the maximum product of 50.
5. Number of Subarrays of Size k with Sum ≥ t
Problem: Given an array of integers, a number k, and a threshold t, find the number of contiguous subarrays of size k whose sum is greater than or equal to t.
Example: arr = [1, 2, 3, 4, 5], k = 2, t = 5
Solution: The subarrays [2, 3], [3, 4], and [4, 5] each have sums greater than or equal to 5, so the result is 3.
6. Count Distinct Elements in Every Subarray of Size k
Problem: Given an array of integers and a number k, find the number of distinct elements in every contiguous subarray of size k.
Example: arr = [1, 2, 1, 3, 4, 2, 3], k = 4
Solution: For subarrays of size 4, the distinct counts are [3, 4, 4, 3].
7. Count Subarrays of Size k with Sum Exactly t
Problem: Given an array of integers, a number k, and a threshold t, find the number of contiguous subarrays of size k whose sum is exactly t.
Example: arr = [1, 2, 3, 4, 5], k = 2, t = 5
Solution: Only the subarray [2, 3] has a sum exactly equal to 5, so the result is 1.
8. Maximum Sum Subarray of Size k with No More Than m Distinct Elements
Problem: Given an array of integers, a number k, and a limit m, find the maximum sum of any contiguous subarray of size k that contains no more than m distinct elements.
Example: arr = [1, 2, 2, 1, 3, 4], k = 3, m = 2
Solution: The subarray [1, 2, 2] has the maximum sum of 5 and no more than 2 distinct elements.
9. Sum of All Subarrays of Size k
Problem: Given an array of integers and a number k, find the sum of all elements in all contiguous subarrays of size k.
Example: arr = [1, 2, 3, 4], k = 2
Solution: The sum of subarrays [1, 2], [2, 3], and [3, 4] is 3 + 5 + 7 = 15.
10. Find Subarray of Size k with Maximum Bitwise AND
Problem: Given an array of integers and a number k, find the contiguous subarray of size k that has the maximum bitwise AND.
Example: arr = [5, 1, 3, 4, 6], k = 2
Solution: The subarray [4, 6] has the maximum bitwise AND of 4.
2. Variable Size Sliding Window
        1. Smallest Subarray with a Given Sum
        Problem: Given an array of integers and a number s, find the length of the smallest contiguous subarray whose sum is greater than or equal to s.
        Example: arr = [2, 1, 5, 2, 3, 2], s = 7
        Solution: The smallest subarray [5, 2] has a sum of 7, and its length is 2.
        2. Longest Substring with k Distinct Characters
        Problem: Given a string and a number k, find the length of the longest substring that contains exactly k distinct characters.
        Example: str = "araaci", k = 2
        Solution: The longest substring "araa" has a length of 4.
        3. Longest Subarray with Sum ≤ k
        Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with a sum less than or equal to k.
        Example: arr = [3, 1, 2, 1, 1, 1, 4, 2, 1], k = 8
        Solution: The longest subarray [3, 1, 2, 1, 1] has a sum of 8 and length of 5.
        4. Shortest Subarray with Sum at Least s
        Problem: Given an array of integers and a number s, find the length of the shortest contiguous subarray whose sum is at least s.
        Example: arr = [2, 3, 1, 2, 4, 3], s = 7
        Solution: The shortest subarray [4, 3] has a sum of 7 and its length is 2.
        5. Longest Subarray with At Most k Distinct Characters
        Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with at most k distinct characters.
        Example: arr = [1, 2, 1, 2, 3], k = 2
        Solution: The longest subarray [1, 2, 1, 2] has a length of 4.
        6. Longest Subarray with Equal Numbers of 0s and 1s
        Problem: Given an array of integers containing only 0s and 1s, find the length of the longest contiguous subarray with an equal number of 0s and 1s.
        Example: arr = [0, 1, 0, 1, 0, 1, 1, 1]
        Solution: The longest subarray [0, 1, 0, 1] has a length of 4.
        7. Maximum Sum Subarray with No More Than k Distinct Elements
        Problem: Given an array of integers and a number k, find the maximum sum of any contiguous subarray with no more than k distinct elements.
        Example: arr = [1, 2, 1, 3, 4, 2, 3], k = 2
        Solution: The subarray [1, 2, 1] has the maximum sum of 4 and no more than 2 distinct elements.
        8. Longest Subarray with At Least k Distinct Characters
        Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with at least k distinct characters.
        Example: arr = [1, 2, 1, 3, 4, 2, 3], k = 3
        Solution: The subarray [1, 3, 4] has the maximum length of 3 with at least 3 distinct characters.
        9. Find All Subarrays with Sum Exactly k
        Problem: Given an array of integers and a number k, find all contiguous subarrays with a sum exactly equal to k.
        Example: arr = [1, 2, 3, 4, 5], k = 5
        Solution: The subarrays [2, 3] and [5] both sum to 5.
        10. Count Number of Subarrays with Product Less Than k
        Problem: Given an array of positive integers and a number k, find the number of contiguous subarrays where the product of all the elements is less than k.
        Example: arr = [10, 5, 2, 6], k = 100
        Solution: There are 8 subarrays that satisfy the condition.
3. Prefix Sum
        1. Range Sum Query
        Problem: Given an array of integers and multiple queries of the form [L, R], return the sum of elements between indices L and R (inclusive).
        Example: arr = [1, 2, 3, 4, 5], queries = [(0, 2), (1, 3)]
        Solution: For (0, 2) the sum is 6, and for (1, 3) the sum is 9.
        2. Find the Subarray with the Given Sum
        Problem: Given an array of integers and a target sum, find a contiguous subarray that adds up to the target sum.
        Example: arr = [1, 2, 3, 7, 5], target_sum = 12
        Solution: The subarray [2, 3, 7] sums to 12.
        3. Maximum Sum Subarray
        Problem: Given an array of integers, find the contiguous subarray with the maximum sum.
        Example: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
        Solution: The subarray [4, -1, 2, 1] has the maximum sum of 6.
        4. Find the Sum of All Subarrays
        Problem: Given an array of integers, find the sum of all possible subarrays.
        Example: arr = [1, 2, 3]
        (1+2+3)+(1,2)+(1,2,3)+(2,3)=
        Solution: The sum of all subarrays is 20.
        5. Count Subarrays with Sum Divisible by k
        Problem: Given an array of integers and a number k, find the number of contiguous subarrays whose sum is divisible by k.
        Example: arr = [4, 5, 0, -2, -3, 1], k = 5
        Solution: There are 7 subarrays whose sum is divisible by 5.
        6. Find Subarrays with Sum Zero
        Problem: Given an array of integers, find all contiguous subarrays whose sum equals zero.
        Example: arr = [4, 2, -3, 1, 6]
        Solution: The subarray [2, -3, 1] sums to 0.
        7. Longest Subarray with Sum Equal to k
        Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with a sum equal to k.
        Example: arr = [1, -1, 5, -2, 3], k = 3
        Solution: The subarray [1, -1, 5, -2] has a length of 4.
        8. Subarray Sum Equals k
        Problem: Given an array of integers and a number k, find the number of contiguous subarrays that sum to k.
        Example: arr = [1, 1, 1], k = 2
        Solution: There are 2 subarrays that sum to 2.
        9. Sum of Subarray Minimums
        Problem: Given an array of integers, find the sum of the minimum value of each contiguous subarray.
        Example: arr = [3, 1, 2, 4]
        Solution: The sum of subarray minimums is 17.
        10. Find Subarray with Maximum Average
        Problem: Given an array of integers and a number k, find the contiguous subarray of size k that has the maximum average.
        Example: arr = [1, 12, -5, -6, 50, 3], k = 4
        Solution: The subarray [12, -5, -6, 50] has the maximum average of 12.75.
4. Two Pointers
1. Find All Subarrays with a Given Sum
Problem: Given an array of integers and a number k, find all contiguous subarrays with a sum equal to k.
Example: arr = [1, 2, 3, 4, 5], k = 5
Solution: The subarrays [2, 3] and [5] each sum to 5.
2. Subarray Product Less Than k
Problem: Given an array of positive integers and a number k, find the number of contiguous subarrays where the product of all the elements is less than k.
Example: arr = [10, 5, 2, 6], k = 100
Solution: There are 8 subarrays that satisfy the condition.
3. Longest Subarray with Sum ≤ k
Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with a sum less than or equal to k.
Example: arr = [3, 1, 2, 1, 1, 1, 4, 2, 1], k = 8
Solution: The longest subarray [3, 1, 2, 1, 1] has a length of 5.
4. Count Subarrays with Sum Between L and R
Problem: Given an array of integers and numbers L and R, find the number of contiguous subarrays whose sum is between L and R.
Example: arr = [1, 4, 2, 3, 5], L = 5, R = 10
Solution: There are 6 subarrays that satisfy the condition.
5. Subarray with Maximum Sum Less Than k
Problem: Given an array of integers and a number k, find the subarray with the maximum sum less than k.
Example: arr = [1, 4, 2, 10, 23, 3, 1, 0, 20], k = 33
Solution: The subarray [4, 2, 10, 23] has the maximum sum of 32.
6. Longest Subarray with At Most k Distinct Elements
Problem: Given an array of integers and a number k, find the length of the longest contiguous subarray with at most k distinct elements.
Example: arr = [1, 2, 1, 2, 3], k = 2
Solution: The longest subarray [1, 2, 1, 2] has a length of 4.
7. Find the Shortest Subarray with Sum Greater Than k
Problem: Given an array of integers and a number k, find the length of the shortest contiguous subarray whose sum is greater than k.
Example: arr = [2, 3, 1, 2, 4, 3], k = 7
Solution: The shortest subarray [4, 3] has a length of 2.
8. Longest Subarray with Product Less Than k
Problem: Given an array of positive integers and a number k, find the length of the longest contiguous subarray where the product of all the elements is less than k.
