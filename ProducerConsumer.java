class Data{
    int n;
    boolean ready= false;
    synchronized void produce(int x){
        while(ready){
            try{
                wait();
            } catch(InterruptedException e){System.out.println(e);}

        }
        n=x;
        ready=true;
        System.out.println("Produced: "+n);
        notify();

    }
synchronized void consume(){
    while(!ready){
        try{
            wait();
        }catch(InterruptedException e){System.out.println(e);}
    }
    System.out.println("consumed "+n);
    ready = false;
    notify();
}
}

class Producer extends Thread{
    Data d;
    Producer(Data d){this.d = d;}
    public void run(){
        for(int i = 1;i<=5;i++){
            d.produce(i);
        }
    }
}




class Consumer extends Thread{
    Data d;
    Consumer(Data d){
        this.d = d;
    }
    public void run(){
        for(int i = 0;i<5;i++){
            d.consume();
        }
    }
}

public class ProducerConsumer{
    public static void main(String[] args) {
        Data d = new Data();
        Producer p1 = new Producer(d);
        Consumer c1 = new Consumer(d);
        p1.start();
        c1.start();
    }
}










