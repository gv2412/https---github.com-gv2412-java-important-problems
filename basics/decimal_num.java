import java.util.*;
public class decimal_num{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        double res=(double)n/m;
        System.out.printf("%.2f",res);
    }
}
