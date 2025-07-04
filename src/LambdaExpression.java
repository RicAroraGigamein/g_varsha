import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LambdaExpression {
    public static void main(String[] args) {
        // Runnable r= new Runnable() {
        //     public void run(){
        //         System.out.println("hello");
        //     }
        // };

        // //with lambda above expression will look 
        // Runnable r1=()->System.out.println("Hello");

        List<String> names=Arrays.asList("abc","def","ghi");
        // lamnda expression part 1 with comparator
        Collections.sort(names,(a,b)->a.compareTo(b));


        //lambda expression using consumer
        names.forEach(name->System.out.println(name));

        //method refrences to print something
        names.forEach(System.out::println);

        //instance method refrences
        names.sort(String::compareTo);
        
    }
}
