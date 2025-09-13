import java.util.*;
public class swapping_num {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Before swap: ");
        int n=s.nextInt();
        int m=s.nextInt();
        System.out.println("after swap without using temperory variable: ");
        swap_without_var(n,m);
        System.out.println("after swap with using temperory variable: ");
        swap_with_var(n,m);
    }
    public static void swap_without_var(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);
    }
    public static void swap_with_var(int a,int b){
        a=a^b;
        b=b^a;
        a=a^b;
        System.out.print(a+" "+b);
    }
}
