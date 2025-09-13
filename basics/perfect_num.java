import java.util.*;
public class perfect_num {
    public static void main(String [] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        perfect(n);
    }
    public static void perfect(int n){
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum+=i;
            }
        }
        if(sum==n){
            System.out.print("perfect number");
        }else{
            System.out.print("Not a perfect number");
        }
    }
}
