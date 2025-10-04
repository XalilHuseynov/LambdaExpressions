import java.util.function.Predicate;

public class ClassTask3 {
    public static void main(String[] args) {

        Predicate<String> checkLength = str -> str.length()>5 ;

        System.out.println(checkLength.test("norm"));
        System.out.println(checkLength.test("normal"));



    }
}
