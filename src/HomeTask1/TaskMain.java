package HomeTask1;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class TaskMain {
    public static void main(String[] args) {

        List<Task> taskList = Arrays.asList(new Task("Home task",true),new Task("Class Task",false),new Task("Additional task",true));


        Consumer<Task> taskConsumer = task -> {
            if(task.isDone()){
                System.out.println("Task : "+task.getDesc()+", is done");
            }else{
                System.out.println("Task : "+task.getDesc()+", on going");
            }
        };
        System.out.println("All info : ");
        taskList.forEach(taskConsumer::accept);

        System.out.println("\nNot done : ");

        Predicate<Task> notDone = task ->!task.isDone();
        taskList.forEach(task->{
            if(notDone.test(task)){
                System.out.println(task.getDesc()+" is not done");

            }
        });


    }
}
