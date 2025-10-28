class MyThread extends Thread {
    String name;

    MyThread(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class isAliveAndJoin {
public static void main(String[] args) {
    MyThread t1 = new MyThread("one");
    MyThread t2 = new MyThread("two");
    t1.start();
    t2.start();
    System.out.println("Is t1 alive? " + t1.isAlive());
    System.out.println("Is t2 alive? " + t2.isAlive());
    try{
            t1.join();
            t2.join();
    }catch(InterruptedException e){
        System.out.println(e);
    }
      System.out.println("Is t1 alive? " + t1.isAlive());
    System.out.println("Is t2 alive? " + t2.isAlive());
}    
}
