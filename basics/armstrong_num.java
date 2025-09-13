import java.util.*;
public class armstrong_num {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(armstrong(n)){
            System.out.print("Armstrong number");
        }else{
            System.out.print("Not a armstrong number");
        }
    }
    public static boolean armstrong(int n){
        int res=n;
        int sum=0;
        int num=String.valueOf(n).length();
        while(n>0){
            int d=n%10;
            sum+=Math.pow(d,num);
            n/=10;
        }
        return sum==res;
    }
}
