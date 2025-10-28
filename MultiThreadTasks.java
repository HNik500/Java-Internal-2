import java.util.Scanner;

class FactorialThread extends Thread {
    int n;
    FactorialThread(int n) { this.n = n; }

    public void run() {
        int fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Factorial of " + n + " = " + fact);
    }
}

class PalindromeThread extends Thread {
    int n;
    PalindromeThread(int n) { this.n = n; }

    public void run() {
        int temp = n, rev = 0;
        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        if (n == rev)
            System.out.println(n + " is a Palindrome");
        else
            System.out.println(n + " is not a Palindrome");
    }
}

class FibonacciThread extends Thread {
    int terms;
    FibonacciThread(int t) { terms = t; }

    public void run() {
        int a = 0, b = 1, c;
        System.out.print("Fibonacci Series: " + a + " " + b);
        for (int i = 2; i < terms; i++) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
        System.out.println();
    }
}

public class MultiThreadTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number for Factorial: ");
        int f = sc.nextInt();

        System.out.print("Enter number to check Palindrome: ");
        int p = sc.nextInt();

        System.out.print("Enter number of terms for Fibonacci: ");
        int fib = sc.nextInt();
        
 FactorialThread f1 = new FactorialThread(f);
        PalindromeThread p1 = new PalindromeThread(p);
        FibonacciThread fib1 = new FibonacciThread(fib);

        f1.start();
        p1.start();
        fib1.start();
        sc.close();
    }
}
