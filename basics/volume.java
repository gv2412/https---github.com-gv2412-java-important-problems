import java.util.*;
public class volume {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("1.cube");
        System.out.println("2.cuboid");
        System.out.println("3.cone");
        System.out.println("4.frustum");
        int n=s.nextInt();
        //AREA OF CUBE
        if(n==1){
            System.out.print("side: ");
            int side=s.nextInt();
            System.out.printf("Volume of cube: "+"%.2f",cube(side));
        }
        //AREA OF CUBOID
        else if(n==2){
             System.out.print("length: ");
             int a=s.nextInt();
              System.out.print("breath: ");
              int b=s.nextInt();
              System.out.print("height: ");
              int c=s.nextInt();
            System.out.printf("Volume of cuboid: "+"%.2f",cuboid(a,b,c));
        }
        //AREA OF CONE
        else if(n==3){
            System.out.print("radius: ");
             int a=s.nextInt();
             System.out.print("height: ");
             int b=s.nextInt();
            System.out.printf("Volume of cone: "+"%.2f",cone(a,b));
        }
        //AREA OF FRUSTUM
        else if(n==4){
            System.out.print("outer radius: ");
             int a=s.nextInt();
              System.out.print("inner radius: ");
              int b=s.nextInt();
              System.out.print("height: ");
              int c=s.nextInt();
            System.out.printf("Volume of frustum: "+"%.2f",frustum(a,b,c));
        }
    }
    public static double cube(int a){
        return a*a*a;
    }
    public static double cuboid(int a,int b,int c){
        return a*b*c;
    }
    public static double cone(int a,int b){
        return (double) (3.14/3)*(a*a)*b;
    }
    public static double frustum(int a,int b,int c){
        return (double) (3.14/3)*c*(a*a+b*b+a*b);
    }
}