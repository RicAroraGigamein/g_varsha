// Array insertion at the start, at the end and in between

public class Array_1_Insertion{
    public static int[] resize(int[] arr){
        int[] newArr=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            newArr[i]=arr[i];
        }
        return newArr;            
    }
    public static int[] insertAtStart(int[] arr, int n, int value){
        if(n==arr.length){
            arr=resize(arr);
        }
        for(int i=n-1;i>=0;i--){
            arr[i+1]=arr[i];
        }
        arr[0]=value;
        return arr;
    }

        public static int[] insertAtAnyPosition(int[] arr, int n, int pos, int value){
        if(n==arr.length){
            arr=resize(arr);
        }
        for(int i=n-1;i>=pos;i--){
            arr[i+1]=arr[i];
        }
        arr[pos]=value;
        return arr;
    }



    public static int[] insertAtEnd(int[] arr,int n, int value){
        if(n==arr.length){
            arr=resize(arr);
        }
        arr[n]=value;
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        int n=arr.length;
        arr=insertAtStart(arr,n,99);
    }
}