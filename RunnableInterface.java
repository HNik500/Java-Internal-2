class Mytask implements Runnable {
    String name;
    Mytask(String name){
        this.name = name;
    }
    public void run() {
      for(int i =1;i<=5;i++){
        System.out.println("Task "+name+" - count "+i);
        try{
            Thread.sleep(500);
        }catch(InterruptedException e){
            System.out.println(e);
        }
      } 
    }
}

public class RunnableInterface {
public static void main(String[] args) {
  Mytask t1 = new Mytask("One");
Mytask t2 = new Mytask("two");

 
 Thread th1 = new Thread(t1);
 Thread th2 = new Thread(t2);
    th2.start();

  th1.start();
}
}