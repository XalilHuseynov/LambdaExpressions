public class ClassTask1 {
    @FunctionalInterface
    interface MathOperation{
        int operate(int a,int b);
    }



    public static void main(String[] args) {
        MathOperation sum = (a,b) -> a+b;
        MathOperation sub = (a,b) -> a-b;
        MathOperation mul = (a,b) -> a*b;
        MathOperation div = (a,b) -> a/b;

        System.out.println("Sum : "+sum.operate(50,10));
        System.out.println("Sub : "+sub.operate(50,10));
        System.out.println("Mul : "+mul.operate(50,10));
        System.out.println("Div : "+div.operate(50,10));




    }



}
