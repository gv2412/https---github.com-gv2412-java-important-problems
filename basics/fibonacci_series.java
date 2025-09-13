import java.util.*;
public class fibonacci_series {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            System.out.print(fibonacci(i)+" ");
        }
    }
    public static int fibonacci(int n){
        if(n<=1) 
        return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }
}
