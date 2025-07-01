import java.util.Arrays;
import java.util.Arrays;
import java.util.stream.IntStream;

public class TraversingArray {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };


        //for loop
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        //foreach loop
        for (int num : arr) {
            System.out.println(num);
        }

        //while loop
        int i = 0;
        while (i < arr.length) {
            System.out.println(arr[i]);
            i++;
        }

        //do while loop
        int j = 0;
        do {
            System.out.println(arr[j]);
            j++;
        } while (j < arr.length);


        //Arrays class stream method
        Arrays.stream(arr).forEach(System.out::println);

        //lamda method
        IntStream.range(0, arr.length)
                .forEach(i -> System.out.println(arr[i]));

    }
}
