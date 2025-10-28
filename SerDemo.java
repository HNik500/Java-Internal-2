import java.io.*;
class Student implements Serializable {
    int id; String name;
    Student(int i, String n) { id = i; name = n; }
}

class SerDemo {
    public static void main(String[] args) throws Exception {
        Student s1 = new Student(1, "Nikhil");
       ObjectOutputStream out = new ObjectOutputStream(new  FileOutputStream("t.txt"));
       out.writeObject(s1);
       out.close();
       System.out.println("Serialized data is saved");
       ObjectInputStream in = new ObjectInputStream(new FileInputStream("t.txt"));
       Student s2 = (Student)in.readObject();
       in.close();
         System.out.println("Deserialized Student: ID = " + s2.id + ", Name = " + s2.name);

    }
}