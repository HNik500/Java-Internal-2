import java.io.*;
class FileWriterDemo {
    public static void main(String[] args) throws Exception {
        FileWriter fw = new FileWriter("demo.txt");
        fw.write("Hello FileWriter!");
        fw.close();
        System.out.println("Written successfully");
    }
}
