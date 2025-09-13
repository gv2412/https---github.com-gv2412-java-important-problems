import java.util.*;
public class palindrome_num {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        palindrome(n);
    }
    public static void palindrome(int n){
        int a=n;
        String res="";
        while(n>0){
            int d=n%10;
            res+=d;
            n/=10;
        }
        int num=Integer.parseInt(res);
        if(num==a){
            System.out.print("Palindrome number");
        }else{
            System.out.print("Not a palindrome number");
        }
    }
}
