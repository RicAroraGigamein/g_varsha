import java.util.*;



public class ListDemo{
    public  static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list){
        ArrayList<Integer> uniqueList=new ArrayList<>();
        for(Integer num:list){
            if(!uniqueList.contains(num)){
                uniqueList.add(num);
            }
        }
        return uniqueList;
    }
    public static void main (String args[]){
    //   List <String> list= new ArrayList<>();
    //   list.add("Apple");
    //   list.add("Banana");
    //   list.add("Orange");
    //   System.out.println(list);
    //   System.out.println("----------------------");
    //   list.remove("Apple");
    //   System.out.println(list);

    // Integer[] arr={10,20,30,40,50};
    // List<Integer> list=new ArrayList<>(Arrays.asList(arr));
    // System.out.println(list);

    // System.out.println(list.get(3));
    // System.out.println(list.contains(21));
    // System.out.println(list.size());


    //remove duplicate elements
ArrayList<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,1,1,2,2,4,5,5,5,6,6));
ArrayList<Integer> result=removeDuplicates(list);
System.out.println(result);

    }
}