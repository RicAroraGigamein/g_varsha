public class Array_1_Insertion {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        // for the end of the array
        // int element=5;

        // int[] newArr=new int[arr.length+1];

        // for(int i=0;i<arr.length;i++){
        // newArr[i]=arr[i];
        // }

        // newArr[arr.length]=element;
        // for(int num:newArr){
        // System.out.println(num);
        // }

        // for the start of the array

        // int element = 0;
        // int[] newArr = new int[arr.length + 1];
        // newArr[0] = element;
        
        // for(int i=0;i<arr.length;i++){
        // newArr[i+1]=arr[i];
        // }
        // for (int num : newArr) {
        //     System.out.println(num);
        // }



        // insert data at any position
        int element=67;
        int pos=3;

        int[] newArr=new int[arr.length+1];
        for(int i=0;i<pos;i++){
            newArr[i]=arr[i];
        }

        newArr[pos]=element;

        for(int i=pos;i<arr.length;i++){
            newArr[i+1]=arr[i];
        }

                for (int num : newArr) {
            System.out.println(num);
        }

    }
}