package oops.appliction;
import java.util.Scanner;
class student{
    String name;
    int age;
    int mark;
    int subject;
    void display(){
        double percentage=(double)mark/subject;
        System.out.println("----------------------------");
        System.out.println("Student details are: ");
        System.out.println("----------------------------");
        System.out.printf("Name: "+name+"\nAge: "+age+"\nMark: "+mark+"\nPercentage: "+"%.2f",percentage);
    }
}

public class students {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        student a=new student();
        System.out.print("Enter name: ");
        a. name = sc.nextLine();
        System.out.print("Enter age: ");
        a.age = sc.nextInt();
        System.out.print("Enter mark: ");
        a.mark = sc.nextInt();
        System.out.print("Enter subject: ");
        a.subject = sc.nextInt();

        a.display();
    }
}