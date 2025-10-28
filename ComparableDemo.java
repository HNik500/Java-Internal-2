import java.util.*;

class Student implements Comparable<Student> {
int id;
String name;
 Student(int id, String name){
    this.id = id;
    this.name = name;
 }  

public int compareTo(Student s){
    return  this.id - s.id;
}
}
public class ComparableDemo {
    public static void main(String[] args) {
        ArrayList<Student> list= new ArrayList<>();
        list.add(new Student(3,"Nikhil"));
        list.add(new Student(1,"Amit"));  
        Collections.sort(list);
 System.out.println("Students sorted by ID (using Comparable):");
 for (Student s: list){
    System.out.println(s.id + " " + s.name);
 }

        
    }
    
}
