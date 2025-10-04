import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class ClassTask6 {
    public static void main(String[] args) {

        List<StudentClassTask6> studentList = Arrays.asList(new StudentClassTask6("Xalilll",90),new StudentClassTask6("malik",70),new StudentClassTask6("Aygunnn",88),new StudentClassTask6("Namiqqq",67));

        Predicate<StudentClassTask6> highScore = student -> student.getScore()>85;

        Predicate<StudentClassTask6> longName = student-> student.getName().length()>5;

        studentList.forEach( student->{
            if(highScore.and(longName).test(student)){
                System.out.println(student);
            }
        });

    }
}
