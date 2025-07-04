import java.util.*;
import java.util.stream.*;

class Person {
    String name;
    List<String> hobbies;

    Person(String name, List<String> hobbies) {
        this.name = name;
        this.hobbies = hobbies;
    }

    public String getName() {
        return name;
    }

    public List<String> getHobbies() {
        return hobbies;
    }
}

public class StreamsDemo {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
            new Person("Tom", Arrays.asList("Reading", "Swimming")),
            new Person("Alice", Arrays.asList("Gaming", "Hiking")),
            new Person("Bob", Arrays.asList("Coding", "Fishing")),
            new Person("Jonathan", Arrays.asList("Drawing", "Running"))
        );

        // 1. Filter people whose name has more than 3 characters
        // 2. Map names to uppercase
        // 3. Collect names into a list
        List<String> upperCaseNames = people.stream()
            .filter(p -> p.getName().length() > 3)            // filter
            .map(p -> p.getName().toUpperCase())              // map
            .collect(Collectors.toList());                    // collect

        System.out.println("Uppercase names (length > 3): " + upperCaseNames);

        // 4. Use flatMap to extract all hobbies into a single list
        List<String> allHobbies = people.stream()
            .flatMap(p -> p.getHobbies().stream())            // flatMap
            .distinct()
            .collect(Collectors.toList());

        System.out.println("All hobbies: " + allHobbies);

        // 5. Use reduce to count total number of characters in all hobbies
        int totalCharactersInHobbies = allHobbies.stream()
            .map(String::length)
            .reduce(0, Integer::sum);                         // reduce

        System.out.println("Total characters in all hobbies: " + totalCharactersInHobbies);
    }
}
