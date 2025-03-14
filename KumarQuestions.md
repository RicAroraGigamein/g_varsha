1. Find the missing number in a given integer array of 1 to 100:

   - Calculate the expected sum of numbers from 1 to 100 using the formula \( n(n+1)/2 \).

   - Subtract the sum of the elements in the array from this expected sum. The result is the missing number.

 

   java

   int findMissingNumber(int[] array) {

       int n = 100;

       int expectedSum = n  (n + 1) / 2;

       int actualSum = 0;

       for (int num : array) {

           actualSum += num;

       }

       return expectedSum - actualSum;

   }

  

 

2. Find the duplicate number on a given integer array:

   - Use a set to track seen numbers. If a number is already in the set, it is the duplicate.

 

   java

   int findDuplicate(int[] array) {

       Set<Integer> seen = new HashSet<>();

       for (int num : array) {

           if (seen.contains(num)) {

               return num;

           }

           seen.add(num);

       }

       return -1; // no duplicate found

   }

  

 

3. Find the largest and smallest number in an unsorted integer array:

   - Iterate through the array, keeping track of the minimum and maximum numbers encountered.

 

   java

   int[] findMinMax(int[] array) {

       int min = Integer.MAX_VALUE;

       int max = Integer.MIN_VALUE;

       for (int num : array) {

           if (num < min) {

               min = num;

           }

           if (num > max) {

               max = num;

           }

       }

       return new int[]{min, max};

   }

  

 

4. Find all pairs of an integer array whose sum is equal to a given number:

   - Use a HashMap to store the difference between the target sum and the current number. Check if this difference exists in the map.

 

   java

   List<int[]> findPairsWithSum(int[] array, int targetSum) {

       List<int[]> pairs = new ArrayList<>();

       Map<Integer, Integer> map = new HashMap<>();

       for (int num : array) {

           if (map.containsKey(targetSum - num)) {

               pairs.add(new int[]{num, targetSum - num});

           }

           map.put(num, num);

       }

       return pairs;

   }

  

 

5. Find duplicate numbers in an array if it contains multiple duplicates:

   - Use a HashMap to count occurrences of each number. Numbers with a count greater than 1 are duplicates.

 

   java

   List<Integer> findDuplicates(int[] array) {

       Map<Integer, Integer> map = new HashMap<>();

       for (int num : array) {

           map.put(num, map.getOrDefault(num, 0) + 1);

       }

       List<Integer> duplicates = new ArrayList<>();

       for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

           if (entry.getValue() > 1) {

               duplicates.add(entry.getKey());

           }

       }

       return duplicates;

   }

  

 

6. Remove duplicates from a given array in Java:

   - Use a LinkedHashSet to maintain the order of elements while removing duplicates.

 

   java

   int[] removeDuplicates(int[] array) {

       Set<Integer> set = new LinkedHashSet<>();

       for (int num : array) {

           set.add(num);

       }

       int[] result = new int[set.size()];

       int index = 0;

       for (int num : set) {

           result[index++] = num;

       }

       return result;

   }

  

 

7. Search a target value in a rotated array:

   - Use binary search with modifications to handle the rotation.

 

   java

   int searchInRotatedArray(int[] array, int target) {

       int left = 0, right = array.length - 1;

       while (left <= right) {

           int mid = left + (right - left) / 2;

           if (array[mid] == target) {

               return mid;

           }

           if (array[left] <= array[mid]) {

               if (array[left] <= target && target < array[mid]) {

                   right = mid - 1;

               } else {

                   left = mid + 1;

               }

           } else {

               if (array[mid] < target && target <= array[right]) {

                   left = mid + 1;

               } else {

                   right = mid - 1;

               }

           }

       }

       return -1;

   }

  

 

8. Find the length of the longest consecutive elements sequence in an unsorted array:

   - Use a HashSet to track elements and find the longest consecutive sequence.

 

   java

   int longestConsecutive(int[] array) {

       Set<Integer> set = new HashSet<>();

       for (int num : array) {

           set.add(num);

       }

       int longestStreak = 0;

       for (int num : set) {

           if (!set.contains(num - 1)) {

               int currentNum = num;

               int currentStreak = 1;

               while (set.contains(currentNum + 1)) {

                   currentNum++;

                   currentStreak++;

               }

               longestStreak = Math.max(longestStreak, currentStreak);

           }

       }

       return longestStreak;

   }

  

 

9. Sort an integer array in place using the quicksort algorithm:

   - Implement quicksort with a recursive approach.

 

   java

   void quicksort(int[] array, int low, int high) {

       if (low < high) {

           int pi = partition(array, low, high);

           quicksort(array, low, pi - 1);

           quicksort(array, pi + 1, high);

       }

   }

 

   int partition(int[] array, int low, int high) {

       int pivot = array[high];

       int i = (low - 1);

       for (int j = low; j < high; j++) {

           if (array[j] <= pivot) {

               i++;

               int temp = array[i];

               array[i] = array[j];

               array[j] = temp;

           }

       }

       int temp = array[i + 1];

       array[i + 1] = array[high];

       array[high] = temp;

       return i + 1;

   }

  

 

10. Remove duplicates from an array in place:

    - Use two pointers to overwrite duplicates and return the new length of the array.

 

    java

    int removeDuplicatesInPlace(int[] array) {

        if (array.length == 0) return 0;

        int index = 1;

        for (int i = 1; i < array.length; i++) {

            if (array[i] != array[i - 1]) {

                array[index++] = array[i];

            }

        }

        return index;

    }

   

 

11. Reverse an array in place in Java:

    - Swap elements from the beginning and end of the array moving towards the center.

 

    java

    void reverseArray(int[] array) {

        int start = 0, end = array.length - 1;

        while (start < end) {

            int temp = array[start];

            array[start] = array[end];

            array[end] = temp;

            start++;

            end--;

        }

    }

   

 

12. Remove duplicates from an array without using any library:

    - Similar to removeDuplicatesInPlace, use two pointers approach.

 

    java

    int[] removeDuplicatesNoLib(int[] array) {

        if (array.length == 0) return new int[0];

        Arrays.sort(array);

        int index = 1;

        for (int i = 1; i < array.length; i++) {

            if (array[i] != array[i - 1]) {

                array[index++] = array[i];

            }

        }

        return Arrays.copyOf(array, index);

    }

   

 

13. Convert a byte array to String:

    - Use the String constructor that takes a byte array.

 

    java

    String byteArrayToString(byte[] byteArray) {

        return new String(byteArray, StandardCharsets.UTF_8);

    }

   

 

14. Difference between an array and a linked list:

    - Arrays provide random access to elements with constant time complexity \(O(1)\), whereas linked lists provide sequential access with linear time complexity \(O(n)\) for access.

    - Arrays have a fixed size while linked lists can dynamically grow and shrink.

 

15. Perform a binary search in a given array:

    - Implement binary search with iterative or recursive approach.

 

    java

    int binarySearch(int[] array, int target) {

        int left = 0, right = array.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (array[mid] == target) {

                return mid;

            }

            if (array[mid] < target) {

                left = mid + 1;

            } else {

                right = mid - 1;

            }

        }

        return -1; // not found

    }

   

 

16. Find the median of two sorted arrays:

    - Use a divide-and-conquer approach to find the median in \(O(\log (m+n))\) time complexity.

 

   

 

java

    double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] A = nums1, B = nums2;

        if (A.length > B.length) { // to ensure A is the smaller array

            A = nums2;

            B = nums1;

        }

        int m = A.length, n = B.length;

        int imin = 0, imax = m, halfLen = (m + n + 1) / 2;

        while (imin <= imax) {

            int i = (imin + imax) / 2;

            int j = halfLen - i;

            if (i < m && B[j-1] > A[i]) {

                imin = i + 1; // i is too small

            } else if (i > 0 && A[i-1] > B[j]) {

                imax = i - 1; // i is too big

            } else { // i is perfect

                int maxOfLeft = 0;

                if (i == 0) { maxOfLeft = B[j-1]; }

                else if (j == 0) { maxOfLeft = A[i-1]; }

                else { maxOfLeft = Math.max(A[i-1], B[j-1]); }

                if ((m + n) % 2 == 1) {

                    return maxOfLeft;

                }

                int minOfRight = 0;

                if (i == m) { minOfRight = B[j]; }

                else if (j == n) { minOfRight = A[i]; }

                else { minOfRight = Math.min(A[i], B[j]); }

                return (maxOfLeft + minOfRight) / 2.0;

            }

        }

        return 0.0;

    }

   

 

17. Rotate an array left and right by a given number K:

    - Rotate left by reversing parts of the array and then the whole array.

 

    java

    void rotateLeft(int[] array, int k) {

        int n = array.length;

        k = k % n;

        reverse(array, 0, k - 1);

        reverse(array, k, n - 1);

        reverse(array, 0, n - 1);

    }

 

    void rotateRight(int[] array, int k) {

        int n = array.length;

        k = k % n;

        reverse(array, 0, n - k - 1);

        reverse(array, n - k, n - 1);

        reverse(array, 0, n - 1);

    }

 

    void reverse(int[] array, int start, int end) {

        while (start < end) {

            int temp = array[start];

            array[start] = array[end];

            array[end] = temp;

            start++;

            end--;

        }

    }

   

 

18. Find duplicates from an unsorted array:

    - Similar to finding duplicates, use a HashMap to track occurrences.

 

    java

    List<Integer> findDuplicatesUnsorted(int[] array) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : array) {

            map.put(num, map.getOrDefault(num, 0) + 1);

        }

        List<Integer> duplicates = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {

                duplicates.add(entry.getKey());

            }

        }

        return duplicates;

    }

   

 

19. Find the starting and ending position of a given value in a sorted array:

    - Use binary search to find the first and last occurrence of the target.

 

    java

    int[] searchRange(int[] nums, int target) {

        int[] result = {-1, -1};

        int left = binarySearchLeft(nums, target);

        if (left == nums.length || nums[left] != target) {

            return result;

        }

        result[0] = left;

        result[1] = binarySearchRight(nums, target) - 1;

        return result;

    }

 

    int binarySearchLeft(int[] nums, int target) {

        int low = 0, high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] < target) {

                low = mid + 1;

            } else {

                high = mid;

            }

        }

        return low;

    }

 

    int binarySearchRight(int[] nums, int target) {

        int low = 0, high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] <= target) {

                low = mid + 1;

            } else {

                high = mid;

            }

        }

        return low;

    }

   

 

20. Find the contiguous subarray with the largest sum:

    - Use Kadane's Algorithm.

 

    ```java

    int maxSubArraySum(int[] array) {

        int maxSoFar = array[0], maxEndingHere = array[0];

        for (int i = 1; i < array.length; i++) {

            maxEndingHere = Math.max(array[i], maxEndingHere + array[i]);

            maxSoFar = Math.max(maxSoFar, maxEndingHere);

        }

        return maxSoFar;

    }

[6:05 PM, 5/18/2024] Mouli Bro Office: How would you create an array of size N in Java, and what initial values are stored in it if it is an array of integers?

You can create an array of size N using the syntax int[] myArray = new int[N];. In Java, an array of integers is initialized with all elements set to 0.

 

How do you store a value in the last cell of an integer array named myArray?

   - You store a value in the last cell of the array by using the index myArray.length - 1. For example, to store the value 12 in the last cell, you would write myArray[myArray.length - 1] = 12;.

 

How can you read N integers from the standard input and store them in an array in Java?

   You can use a Scanner object to read N integers from the standard input and store them in an array as follows:

 

     Scanner scanner = new Scanner(System.in);

     int N = scanner.nextInt();

     int[] myArray = new int[N];

     for (int i = 0; i < N; i++) {

         myArray[i] = scanner.nextInt();

     }

 

 

Given an array myArray of size N, how would you print each element on a new line in Java?

 You can print each element of the array on a new line using a loop:

    

     for (int i = 0; i < myArray.length; i++) {

         System.out.println(myArray[i]);

     }

 

 

 In the context of the provided problem, how would you initialize an array and populate it with values read from the input, ensuring the first value is stored in the first index and so on?

   You initialize and populate the array as follows:

      Scanner scanner = new Scanner(System.in);

     int N = scanner.nextInt();

     int[] myArray = new int[N];

     for (int i = 0; i < N; i++) {

         myArray[i] = scanner.nextInt();

     }

     // Locked code will print the array elements

 

 

Creating and Initializing an Array

 

Write a Java program to create an array of integers with a size of 5. Initialize the array with the values {1, 2, 3, 4, 5} and print the elements of the array.

Finding the Maximum Element

 

Write a Java program to find the maximum element in a one-dimensional integer array.

Reversing an Array

 

Write a Java program to reverse the elements of a one-dimensional array.

Sum of Array Elements

 

Write a Java program to calculate the sum of all elements in a one-dimensional integer array.

Checking for a Specific Value

 

Write a Java program to check if a specific value (e.g., 3) exists in a one-dimensional integer array.

[6:06 PM, 5/18/2024] Mouli Bro Office: How do you find the missing number in a given integer array of 1 to 100? 

How do you find the duplicate number on a given integer array? 

How do you find the largest and smallest number in an unsorted integer array? 

How do you find all pairs of an integer array whose sum is equal to a given number? 

How do you find duplicate numbers in an array if it contains multiple duplicates? 

How to remove duplicates from a given array in Java? 

How do you search a target value in a rotated array? 

Given an unsorted array of integers, find the length of the longest consecutive elements sequence? 

How is an integer array sorted in place using the quicksort algorithm? 

How do you remove duplicates from an array in place? 

How do you reverse an array in place in Java? 

How are duplicates removed from an array without using any library?

How to convert a byte array to String? 

What is the difference between an array and a linked list? 

How do you perform a binary search in a given array? 

How to find a median of two sorts arrays? 

How to rotate an array left and right by a given number K? 

How do you find duplicates from an unsorted array? 

Given an array of integers sorted in ascending order, find the starting and ending position of a given value? 

Given an integer array, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum? 

 

 

Find a peak element which is not smaller than its neighborsFind the minimum and maximum element in an arrayWrite a program to reverse the arrayWrite a program to sort the given arrayFind the Kth largest and Kth smallest number in an arrayFind the occurrence of an integer in the arraySort the array of 0s, 1s, and 2sFind the subarray with a given sumMove all the negative elements to one side of the arrayFind the union and intersection of two sorted arraysWrite a program to cyclically rotate an array by oneFind the missing integerCount pairs with the given sumFind duplicates in an arraySort an array using the quicksort algorithmFind common elements in three sorted arraysFind the first repeating element in an array of integersFind the first non-repeating element in a given array of integersFind subarrays with equal 1s and 0sRearrange the array in alternating positive and negative itemsFind if there is any subarray with a sum equal to zeroFind the largest sum contiguous subarray
Find the factorial of a large number
Find the maximum product subarray
Find the longest consecutive subsequenceFind the minimum element in a rotated and sorted arrayFind the max sum in the configurationMinimum platforms neededMinimize the maximum difference between the heightsFind the minimum number of jumps to reach the endSolve the stock span problemFind a triplet that sums to a given valueFind the smallest positive missing numberFind the row with a maximum number of 1’sPrint the matrix in a spiral mannerFind whether an array is a subset of another arrayImplement two stacks in an arrayFind the majority elementCreate a wave arraySolve the trapping rainwater problemFind the maximum indexFind the max sum path in two arraysFind the missing and repeating elementsSolve the stock buy and sell problemFind a pair with the given sum in a sorted arraySolve the chocolate distribution problemPartition the array into subsets with equal sumFind the smallest positive integer that can’t be represented as a sumSolve the coin change problemFind the longest alternating subsequence

1. Find the longest sequence of zeros in the binary representation of an integer.

2. Rotate an array to the right by a given number of steps.

3. Find the value that occurs in an odd number of elements.

4. Count the minimal number of jumps from position X to Y.

5. Find the missing element in a given permutation.

6. Minimize the value \(|(A[0] + ... + A[P-1]) - (A[P] + ... + A[N-1])|\).

7. Find the earliest time when a frog can jump to the other side of a river.

8. Check whether array A is a permutation.

9. Calculate the values of counters after applying all alternating operations: increase counter by 1; set value of all counters to current maximum.

10. Find the smallest positive integer that does not occur in a given sequence.

11. Count the number of passing cars on the road.

12. Compute number of integers divisible by k in range [a..b].

13. Find the minimal nucleotide from a range of sequence DNA.

14. Find the minimal average of any slice containing at least two elements.

15. Compute the number of distinct values in an array.

16. Maximize \(A[P] \times A[Q] \times A[R]\) for any triplet (P, Q, R).

17. Determine whether a triangle can be built from a given set of edges.

18. Compute the number of intersections in a sequence of discs.

19. Determine whether a given string of parentheses (multiple types) is properly nested.

20. N voracious fish are moving along a river. Calculate how many fish are alive.

21. Determine whether a given string of parentheses (single type) is properly nested.

22. Cover the "Manhattan skyline" using the minimum number of rectangles.

23. Find an index of an array such that its value occurs at more than half of the indices in the array.

24. Find the index S such that the leaders of the sequences \(A[0], A[1], ..., A[S]\) and \(A[S + 1], A[S + 2], ..., A[N - 1]\) are the same.

25. Given a log of stock prices, compute the maximum possible earning.

26. Find a maximum sum of a compact subsequence of array elements.

27. Find the maximal sum of any double slice.

28. Count the factors of a given number n.

29. Find the minimal perimeter of any rectangle whose area equals N.

30. Find the maximum number of flags that can be set on mountain peaks.

31. Divide an array into the maximum number of same-sized blocks, each of which should contain an index P such that \(A[P - 1] < A[P] > A[P + 1]\).

32. Calculate the number of elements of an array that are not divisors of each element.

33. Count the semiprime numbers in the given range [a..b].

34. There are N chocolates in a circle. Count the number of chocolates you will eat.

35. Check whether two numbers have the same prime divisors.

36. Count the minimum number of jumps required for a frog to get to the other side of a river.

37. Count the number of different ways of climbing to the top of a ladder.

38. Divide array A into K blocks and minimize the largest sum of any block.

39. Count the minimum number of nails that allow a series of planks to be nailed.

40. Compute the number of distinct absolute values of sorted array elements.

41. Count the number of distinct slices (containing only unique numbers).

42. Count the number of triangles that can be built from a given set of edges.

43. Find the minimal absolute value of a sum of two elements.

44. Find a maximal set of non-overlapping segments.

45. Tie adjacent ropes to achieve the maximum number of ropes of length >= K.

46. In a given array, find the subset of maximal sum in which the distance between consecutive elements is at most 6.

47. Given an array of integers, find the lowest absolute sum of elements.

