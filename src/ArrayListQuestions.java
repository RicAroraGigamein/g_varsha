// import java.util.ArrayList;
// import java.util.Arrays;

// public class ArrayListQuestions {

//     public static int mostFrequentElement(ArrayList<Integer> list){
//         int maxCount=0,mostFrequent=-1;
//         for(int i=0;i<list.size();i++){
//             int count=0;
//             for(int j=0;j<list.size();j++){
//                 if(list.get(i).equals(list.get(j))){
//                     count++;
//                 }
//             }

//             if(count>maxCount){
//                 maxCount=count;
//                 mostFrequent=list.get(i);
//             }
//         }
//         return mostFrequent;
//     }
//     public static void main(String[] args) {
//         //ALready did duplicate arraylist question

//         //most frequent num in arraylist
//         ArrayList<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,1,1,2,2,2,4,5,5,5,6,6));
//         System.out.println("Most frequent element"+mostFrequentElement(list));
//     }
// }


public class ArrayListQuestions{

    public static void countOccurences(int[] arr){
        boolean[] counted= new boolean[arr.length];

        for(int i=0;i<arr.length;i++){
            if(counted[i]) continue;

            int count=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    counted[j]=true;
                }
            }
            System.out.println(arr[i]+" occurs "+count+ " times");
        }
    }
    public static void main(String[] args) {
        int[] arr={3,1,4,4,2,1,4,2,2,2};
        countOccurences(arr);
    }
}