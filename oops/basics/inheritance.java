package oops.basics;
import java.util.*;
class numbers{
    private int a;
    private int b;
    int sum(int a,int b){
        return (a+b);
    }
}
class num extends numbers{
    public int diff(int a,int b){
        return a-b;
    }
}

class inheritance{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        num add=new num();
        System.out.println("addition: "+add.sum(a,b));
         System.out.print("subtraction: "+add.diff(a,b));
    }
}