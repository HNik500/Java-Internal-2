//11. Write a Java Program to illustrate the concept of Generic Methods using multiple Type  
//Parameters.



class GenericMethod{
    static <A,B> void Display(A a, B b){
        System.out.println(a+" "+b);
    }
}







public class MultipleTypeParaMethod {
    public static void main(String[] args) {
      

        GenericMethod.Display(3.14,"pie value");
        GenericMethod.Display("Age", 25);
        GenericMethod.Display(3.14, true);

    }
}
