import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ClassTask5 implements Comparator<String> {
    public static void main(String[] args) {

        List<String> stringList = Arrays.asList("Leyla", "Ali", "Zaur", "Emin");

        stringList.sort(new ClassTask5());
        stringList.forEach(System.out::println);


    }

    @Override
    public int compare(String o1, String o2) {
        return o1.length()-o2.length() ;
    }
}
