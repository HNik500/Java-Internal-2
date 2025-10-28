import java.util.*;

class TableThread extends Thread {
    int num;

    TableThread(int num) {
        this.num = num;
    }

    public void run() {
        System.out.println("Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
            try {
                Thread.sleep(300); // small delay for clarity
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println();
    }
}

public class MultiplicationTables {
    public static void main(String[] args) {
        TableThread t1 = new TableThread(3);
        TableThread t2 = new TableThread(5);
        TableThread t3 = new TableThread(7);

        t1.start();
        t2.start();
        t3.start();
    }
}
