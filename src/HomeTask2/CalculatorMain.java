package HomeTask2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String,MathOperation> operations = new HashMap<>();

        MathOperation sum = (a,b)->a+b;
        MathOperation sub = (a,b) -> a-b;
        MathOperation div = (a,b)->a/b;
        MathOperation mul = (a,b) ->a*b;

        operations.put("*",mul);
        operations.put("-",sub);
        operations.put("+",sum);
        operations.put("/",div);

        System.out.println(operations);

        String op;
        double num1,num2;
        System.out.print("Enter operation : ('+' , '-', '*', '/') : ");
        op=input.nextLine();
        System.out.print("Enter num 1: ");
        num1=input.nextDouble();
        System.out.print("Enter num 2: ");
        num2= input.nextDouble();

        String selected=null;
        MathOperation currentOperation = null;
        for(Map.Entry<String,MathOperation> entry : operations.entrySet()){
            if(op.equalsIgnoreCase(entry.getKey())){
                selected = entry.getKey();
                currentOperation = entry.getValue();
            }
        }
        if(selected!=null){
            System.out.println("Result : "+currentOperation.calculate(num1, num2));
        }else{
            System.out.println("Invalid operation!");
        }

    }
}
