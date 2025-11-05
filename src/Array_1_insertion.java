public class Array_1_Insertion {

    public static void main(String[] args) {
        // int[] arr={10,20,30,40,50};
        // int n=5;
        // int element=60;
        // int[] newArr=new int[arr.length+1];

        // for(int i=0;i<arr.length;i++){
        //     newArr[i]=arr[i];
        // }
        // newArr[n]=element;

        // to insert start 
        
        // for(int i=1;i<arr.length;i++){
        //     newArr[i]=arr[i-1];
        // }
        // newArr[0]=element;

        // at any given position



        // at any given position
         int[] arr = {10, 20, 30, 40, 50};
        int n = 5;
        int element = 25;
        int pos = 3; 
        int[] newArr = new int[n + 1];

        for (int i = 0; i < pos - 1; i++) {
            newArr[i] = arr[i];
        }

        newArr[pos - 1] = element;

        for (int i = pos; i <= n; i++) {
            newArr[i] = arr[i - 1];
        }

        n++;

        System.out.print("After inserting at position " + pos + ": ");
        for (int i = 0; i < n; i++) {
            System.out.print(newArr[i] + " ");
        }

    }

    
}

// O(n)
// O(logn)
// O(1)
// O(nlogn)
// O(n^2)
// O(2^n)