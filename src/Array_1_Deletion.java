

    public class Array_1_Deletion {
    public static void main(String[] args) {
        int[] arr = new int[5]; // capacity 5
        arr[0] = 10; arr[1] = 20; arr[2] = 30; arr[3] = 40; arr[4] = 50;
        int n = 5; // number of elements

        // 1) Delete at End
        n--; // simply reduce logical size
        // arr still contains old value at arr[n], but considered unused
        print(arr, n, "After deleting at end");

        // reset for next example
        arr = new int[]{10,20,30,40,50}; n = 5;

        // 2) Delete at Start (index 0)
        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1]; // shift left
        }
        n--; // logical size decreased
        print(arr, n, "After deleting at start");

        // reset for next example
        arr = new int[]{10,20,30,40,50}; n = 5;

        // 3) Delete at Any Position (1-based pos)
        int pos = 3; // delete 3rd element (value 30)
        if (pos >= 1 && pos <= n) {
            int idx = pos - 1;
            for (int i = idx; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            n--;
        } else {
            System.out.println("Invalid position");
        }
        print(arr, n, "After deleting at position " + pos);
    }

    static void print(int[] arr, int n, String msg) {
        System.out.print(msg + ": ");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}

