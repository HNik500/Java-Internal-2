class ArrayPrinter{
    static <T> void printArray(T[] arr){
        for(T x: arr){
            System.out.println(x + " ");  
        }
    }
}

public class GenericArrayValue {
    public static void main(String[] args) {
    Integer[] nums = {1, 2, 3};
        String[] words = {"A", "B", "C"};
       ArrayPrinter.printArray(nums);
        ArrayPrinter.printArray(words);
    }
}