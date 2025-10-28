// Program to demonstrate different types of Lambda Expressions in Java

interface Greeting {
    void sayHello();
}

interface Addable {
    int add(int a, int b);
}

interface Square {
    int calculate(int x);
}

public class LambdaExample {
    public static void main(String[] args) {

        // 1️⃣ No Parameter Lambda Expression
        Greeting g = () -> System.out.println("Hello! This is a no-parameter lambda.");
        g.sayHello();

        // 2️⃣ Single Parameter Lambda Expression
        Square s = (x) -> x * x;
        System.out.println("Square of 5 = " + s.calculate(5));

        // 3️⃣ Multiple Parameter Lambda Expression
        Addable add = (a, b) -> a + b;
        System.out.println("Sum of 10 and 20 = " + add.add(10, 20));

        // 4️⃣ Lambda Expression with Multiple Statements
        Addable addVerbose = (a, b) -> {
            System.out.println("Adding " + a + " and " + b);
            int result = a + b;
            return result;
        };
        System.out.println("Result = " + addVerbose.add(5, 15));
    }
}
