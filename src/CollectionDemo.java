import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class CollectionDemo {
    public static void main(String[] args) {
        // ArrayList<String> list1 = new ArrayList<>(); // default
        // ArrayList<Integer> list2 = new ArrayList<>(20); // with initial capacity
        // List<String> list3 = new ArrayList<>(); // using List reference (best
        // practice)

        // adding elements
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple"); // add at end
        fruits.add("Banana");
        fruits.add(1, "Mango"); // add at specific index
        System.out.println(fruits); // [Apple, Mango, Banana]

        // access elements
        System.out.println(fruits.get(0)); // Apple
        System.out.println(fruits.get(2)); // Banana

        // update elements
        fruits.set(1, "Orange"); // replaces Mango with Orange
        System.out.println(fruits); // [Apple, Orange, Banana]

        // remove elements
        fruits.remove(0); // removes by index (Apple removed)
        fruits.remove("Banana"); // removes by object
        System.out.println(fruits); // [Orange]

        // checking elemnts
        System.out.println(fruits.contains("Orange")); // true
        System.out.println(fruits.isEmpty()); // false
        System.out.println(fruits.size()); // 1

        // Iteration Methods

        // for loop
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i));
        }

        // enhanced for loop
        for (String f : fruits) {
            System.out.println(f);
        }

        // Iterator
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // lambda
        fruits.forEach(f -> System.out.println(f));

        // sorting
        Collections.sort(fruits); // Ascending order
        Collections.sort(fruits, Collections.reverseOrder()); // Descending

        // other opeators
        fruits.clear(); // remove all elements
        System.out.println(fruits.isEmpty()); // true

        ArrayList<String> copyList = new ArrayList<>(fruits); // clone

    }
}
