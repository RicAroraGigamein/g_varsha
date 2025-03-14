import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        // List<Integer> numbers=Arrays.asList(1,2,3,4,5);
        // Stream<Integer> stream= numbers.stream();
        // stream.forEach(System.out::println);

        // List<Integer> numbers=Arrays.asList(34,22,11,67,45,78,90);
        // List<Integer> sortedList=numbers.stream().sorted().collect(Collectors.toList());
        //         System.out.println(sortedList);

        // to get even numbers
        // List<Integer> evens=numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
        // System.out.println(evens);


                //parallel streams
                List<Integer> numbers=Arrays.asList(34,22,11,67,45,78,90);
                long count=numbers.parallelStream().filter(n->n%2==0).count();
                System.out.println(count);
    }
}
