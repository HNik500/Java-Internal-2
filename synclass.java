
class Counter{
    synchronized void printCount(String name){
        for(int i =1;i<=3;i++){
            System.out.println(name+":"+i);
        }
    }
}

public class synclass extends Thread{
Counter c;
String name;
synclass    (Counter c, String n){
    this.c =c;
    name = n;
}
public void run(){
    c.printCount(name);
}
public static void main(String[] args) {
    Counter obj = new Counter();
    new synclass(obj,"A").start();
    new synclass(obj,"B").start();


}
}