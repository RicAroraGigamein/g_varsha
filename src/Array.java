import java.util.Arrays;

public class Array {
   public static void main(String[] args) {
    // int[] numbers={10,20,30,40,50};
    // // for(int i=0;i<numbers.length;i++){
    // //     System.out.println(numbers[i]);
    // // }

    // //for each
    // for(int num : numbers){
    //     System.out.println(num);
    // }

    // //length
    // System.out.println(numbers.length);
    // sort array
    int[] numbers={23,43,54,21,2,6,7,88,9};
    System.out.println("Before sort----------");
    System.out.println(Arrays.toString(numbers));
    Arrays.sort(numbers);
        System.out.println("After sort-----------");
    System.out.println(Arrays.toString(numbers));
   } 
}
