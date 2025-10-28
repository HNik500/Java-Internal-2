class Box<T>{
    T value;
    Box(T v){
        value = v;
    }
    void show(){
        System.out.println("Value: "+value);
    }

}


public class GenericClass{
        public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(10);
        Box<String>b2 = new Box<>("Helo");
        b1.show();
        b2.show();
    }
}