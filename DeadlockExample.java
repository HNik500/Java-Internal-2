class Resource {
    synchronized void methodA(Resource r) {
        System.out.println(Thread.currentThread().getName() + " locked methodA");
        try { Thread.sleep(100); } catch (Exception e) {}
        System.out.println(Thread.currentThread().getName() + " trying to call methodB");
        r.methodB();
    }

    synchronized void methodB() {
        System.out.println(Thread.currentThread().getName() + " locked methodB");
    }
}

public class DeadlockExample {
    public static void main(String[] args) {
        Resource r1 = new Resource();
        Resource r2 = new Resource();

        // Thread 1 tries to lock r1, then r2
        Thread t1 = new Thread(() -> r1.methodA(r2), "Thread-1");

        // Thread 2 tries to lock r2, then r1
        Thread t2 = new Thread(() -> r2.methodA(r1), "Thread-2");

        t1.start();
        t2.start();
    }
}
