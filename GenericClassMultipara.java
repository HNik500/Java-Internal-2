//Write a Java Program to illustrate the concept of Generic Classes using multiple Type  
//Parameters
class Pair <T,K>{
    T value;
     K value2;
    Pair(T t, K k){
value = t;
value2 = k;
    }
    void show(){
        System.out.println("Value 1: "+value+" Value 2: "+value2);
    }
}



public class GenericClassMultipara {
    public static void main(String[] args) {
        Pair<Integer,String> p1 = new Pair<>(1,"One");
        Pair<String,Double> p2 = new Pair<>("Pi",3.14);
        p1.show();
        p2.show();
    }
}
