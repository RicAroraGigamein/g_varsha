import java.util.HashMap;
import java.util.HashSet;

public class HashMapDemo {
    public static void main(String[] args) {
        // HashMap<String,String> map=new HashMap<>();
        // map.put("name1","Alice");
        // map.put("name2","John");
        // map.put("name3","Jane");
        // System.out.println(map);

 

        //
        // map.put(null,"Alice");
        // map.put(null,"John");
        // map.put("A",null);
        // map.put("B",null);
        // map.put("C","John");
        // map.put("D","Jane");
        // System.out.println(map);

        // HashMap<Integer,String> map=new HashMap<>();
        // map.put(1,"Apple");
        // map.put(2,"Banana");
        // map.put(3,"Cherry");

        // System.out.println(map.get(2));

        HashMap<Integer,String> map=new HashMap<>();
        map.put(1,"Apple");
        map.put(2,"Banana");
        map.put(3,"Cherry");


        System.out.println(map.get(2));
        //Hashset

        HashSet<Integer> set= new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(3);
        System.out.println(set);
    }
}



// key features 
//   stores data in key value pair
//    keys must be unique, values can be duplicated
//    Allow one null key and multiple null values