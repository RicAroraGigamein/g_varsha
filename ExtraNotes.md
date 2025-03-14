### Array Topics
      insertion
      deletion
      sorting
      searching/traversing
      



The choice of sorting algorithm depends on various factors like the size of the array, whether it's nearly sorted or completely random, memory constraints, and desired time complexity. Here are some scenarios and corresponding sorting algorithms:

1. Small Arrays (less than 10-20 elements): Insertion Sort or Selection Sort perform well due to their simplicity and low overhead.
2. Nearly Sorted Arrays: Insertion Sort or Bubble Sort are efficient because they have a linear time complexity when the array is almost sorted.
3. Large Arrays: Merge Sort, Quick Sort, or Heap Sort are efficient for large arrays due to their average and worst-case time complexities being O(n log n).
4. Arrays with Limited Memory: Merge Sort might be preferred because it has a stable O(n log n) time complexity and doesn't require additional memory like Quick Sort or Heap Sort.
5. Arrays with Many Duplicate Elements: Counting Sort or Radix Sort can be effective when there's a large number of duplicates as they have linear time complexity.
6. Online Sorting (Data arriving continuously): Insertion Sort or Shell Sort might be suitable as they can efficiently handle data as it arrives.
7. Stable Sorting: If maintaining the order of equal elements is important, algorithms like Merge Sort, Bubble Sort, or Insertion Sort are preferred as they are stable.
8. External Sorting (Data too large to fit in memory): External Merge Sort is commonly used as it minimizes the amount of data being held in memory at once by sorting chunks of data that fit in memory.








Algorithm	           Time Complexity	         Space Complexity          (Worst Case)



Selection Sort	O(N^2)	O(N^2)	O(N^2)	O(1)
Insertion Sort	O(N^2)	O(N^2)	O(N^2)	O(1)
Bubble Sort	O(N^2)	O(N^2)	O(N^2)	O(1)
Merge Sort	O(N log N)	O(N log N)	O(N log N)	O(N)
Quick Sort	O(N log N)	O(N log N)	O(N^2)  	O(N)
Heap Sort	O(N log N)	O(N log N)	O(N log N)	O(1)
Counting Sort	O(N + K)	O(N + K)	O(N + K)	O(K)
Radix Sort	O(N * K)	O(N * K)	O(N * K)	O(N + K)
Bucket Sort	O(N + K)	O(N + K)	O(N^2)	O(N)
Count Sort	O(N+K)	O(N+K)	O(N+K)	O(N+K)
Shell Sort	O(1)	O(1) to O(Nlog2N)	O(1) to O(Nlog2N)	O(1)
Tim Sort	O(N)	O(NlogN)	O(NlogN)	O(N)
Tree Sort	O(N)	O(NlogN)	O(N2)	O(N)
Cube Sort	O(N)	O(NlogN)	O(NlogN)	O(N)