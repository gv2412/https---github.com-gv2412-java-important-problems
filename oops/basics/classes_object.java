package oops.basics;
import java.util.*;
class person{
    Scanner s=new Scanner(System.in);
    String name=s.nextLine();
    int age=s.nextInt();
}
public class classes_object {
    public static void main(String[] args){
    person a=new person();
    System.out.println("name: "+a.name);
    System.out.print("Age: "+a.age);   
    }
}
