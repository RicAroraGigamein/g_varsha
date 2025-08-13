

// public class StringDemo {
//     public static void main(String[] args) {
//         String s1 = "Hello";   // stored in SCP
//         String s2 = "Hello";   // reuses the SCP object
//         String s3 = new String("Hello"); // stored in heap, new object
//         String s4 = new String("Hello");
//         String s5=s4;

//         System.out.println(s1 == s2);
//         System.out.println(s1 == s3); 
//         System.out.println(s4 == s3); 
//         System.out.println(s4 == s5); 
//     }
// }


// STringbuilder
public class StringDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.insert(6, "Java ");
        System.out.println(sb);
        sb.delete(0, 5);
        sb.reverse();
        
        System.out.println(sb); // output depends on sequence of ops
    }
}
