import java.time.LocalDate;
import java.util.function.Supplier;

public class ClassTask4 {
    public static void main(String[] args) {

        Supplier<LocalDate> today = () -> LocalDate.now();
        System.out.println("Today : ["+today.get()+"]");



    }
}
