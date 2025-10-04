import com.sun.jdi.ArrayReference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ClassTask2 {




    public static void main(String[] args) {

        List<String> stringList = Arrays.asList("Salam","Lambda","Java");

        Consumer<String> consumer = s -> System.out.println(s+" ----> "+s.length());

        stringList.forEach(consumer::accept);




    }
}
