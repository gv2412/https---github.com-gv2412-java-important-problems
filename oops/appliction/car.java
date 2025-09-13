package oops.appliction;
import java.util.*;
class cars{
    String name,model;
    double distance,speed;
    cars(String name,String models,double distance,double speed){
        this.name=name;
        this.model=model;
        this.distance=distance;
        this.speed=speed;
    }
    public double timetaken(){
        double time=(double)distance/speed;
        return time;
    }
    public void display(){
        System.out.println("----------------------------");
        System.out.println("Details of the car: ");
        System.out.println("----------------------------");

        System.out.printf("Name: "+name+"\nBrand: "+model+"\nMillage: "+distance+"\nspeed: "+speed+"\ntime (km):"+"%.3f",timetaken());
    }

}
public class car {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
        System.out.print("Enter car name: ");
        String name = sc.nextLine();
        System.out.print("Enter car brand: ");
        String model = sc.nextLine();
        System.out.print("Enter capacity: ");
        double distance = sc.nextDouble();
        System.out.print("Enter speed: ");
        double speed = sc.nextDouble();

        cars a=new cars(name,model,distance,speed);
        a.display();
    }
}