import java.util.*;
public class happy_num {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        
        while(n!=1){
            int num=n;
            n=check(n);
        }
        if(n==1){
            System.out.print("Happy number");
        }else{
            System.out.print("not a happy number");
        }
    }
    public static int check(int n){
            int sum=0;
            while(n>0&&sum!=1){
                int d=n%10;
                sum+=d*d;
                n/=10;
            }
            return sum;
    }
}
