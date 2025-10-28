import java.io.*;
class BufferedWriterDemo {
    public static void main(String[] args) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter("demo.txt"));
        bw.write("Hello BufferedWriter!");
        bw.close();
        System.out.println("Data written");
    }
}
