import java.util.*;
public class lcm_gcd {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        int n1=lcm(n,m);
        int n2=gcd(n,m);
        System.out.println("lcm : "+n1);
        System.out.println("Gcd : "+n2);
    }
    public static int lcm(int a ,int b){
        return (a*b)/gcd(a,b);
    }
    public static int gcd(int a ,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}
