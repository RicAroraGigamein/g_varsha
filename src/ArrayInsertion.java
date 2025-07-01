
public class ArrayInsertion {
    public static void main(String[] args) {
        int[] arr = new int[6];  
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;
        int n = 5; 

        int insertPos = 2; 
        int insertValue = 25;

        for (int i = n; i > insertPos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[insertPos] = insertValue;
        n++;

        System.out.print("Array after insertion: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
