import java.util.*;
public class area {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("1.Square");
        System.out.println("2.Rectangle");
        System.out.println("3.Circle");
        System.out.println("4.Triangle");
        int n=s.nextInt();
        //AREA OF SQUARE
        if(n==1){
            System.out.print("side: ");
            int side=s.nextInt();
            System.out.print("Area of square: "+square(side));
        }
        //AREA OF RECTANGLE
        else if(n==2){
             System.out.print("length: ");
             int a=s.nextInt();
              System.out.print("breath: ");
              int b=s.nextInt();
            System.out.print("Area of Rectangle: "+rectangle(a,b));
        }
        //AREA OF CIRCLE
        else if(n==3){
            System.out.print("radius: ");
             int a=s.nextInt();
            System.out.print("Area of circle: "+circle(a));
        }
        //AREA OF TRIANGLE
        else if(n==4){
            System.out.print("length: ");
             int a=s.nextInt();
              System.out.print("height: ");
              int b=s.nextInt();
            System.out.print("Area of Triangle: "+triangle(a,b));
        }
    }
    public static double square(int a){
        return a*a;
    }
    public static double rectangle(int a,int b){
        return a*b;
    }
    public static double circle(int a){
        return (double)3.14*a*a;
    }
    public static double triangle(int a,int b){
        return (double)0.5*a*b;
    }
}
