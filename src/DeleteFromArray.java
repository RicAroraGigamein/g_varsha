public class DeleteFromArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int n = 5; 

        int deletePos = 2; 

        for (int i = deletePos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        n--; 
        System.out.print("Array after deletion: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
