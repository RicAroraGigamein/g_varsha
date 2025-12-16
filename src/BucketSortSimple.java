// import java.util.*;

// public class BucketSort {

//     public static void bucketSort(float[] arr) {
//         int n = arr.length;

//         // Create empty buckets
//         ArrayList<Float>[] buckets = new ArrayList[n];
//         for (int i = 0; i < n; i++) {
//             buckets[i] = new ArrayList<>();
//         }

//         // Put array elements into buckets
//         for (float value : arr) {
//             int bucketIndex = (int) (value * n);
//             buckets[bucketIndex].add(value);
//         }

//         //  Sort individual buckets
//         for (int i = 0; i < n; i++) {
//             Collections.sort(buckets[i]); // Insertion sort can also be used
//         }

//         //  Concatenate all buckets into arr[]
//         int index = 0;
//         for (int i = 0; i < n; i++) {
//             for (float value : buckets[i]) {
//                 arr[index++] = value;
//             }
//         }
//     }

//     // Driver code
//     public static void main(String[] args) {
//         float[] arr = {0.78f, 0.17f, 0.39f, 0.26f, 0.72f, 0.94f, 0.21f, 0.12f, 0.23f, 0.68f};

//         bucketSort(arr);

//         for (float x : arr) {
//             System.out.print(x + " ");
//         }
//     }
// }



public class BucketSortSimple {

    public static void bucketSort(int[] arr) {

        // Step 1: Find maximum element
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Step 2: Create bucket array
        int[] bucket = new int[max + 1];
        System.out.println("bucket"+bucket);

        // Step 3: Store frequencies
        for (int i = 0; i < arr.length; i++) {
            bucket[arr[i]]++;
        }
System.out.println("bucket"+bucket);
        // Step 4: Reconstruct sorted array
        int index = 0;
        for (int i = 0; i < bucket.length; i++) {
            while (bucket[i] > 0) {
                arr[index++] = i;
                bucket[i]--;
            }
        }
    }

    // Driver code
    public static void main(String[] args) {
        int[] arr = {5, 3, 2, 6, 4, 3, 1};

        bucketSort(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
