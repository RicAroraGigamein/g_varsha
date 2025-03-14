import java.util.Arrays;
import java.util.List;

public class LambaDemo {
    public static void main(String[] args) {
      List<String> names=Arrays.asList("John","Alice","Bob");
      names.sort((a,b)->a.compareTo(b));
      System.out.println(names);
    }
}
