package arrays;
import java.util.*;
public class array_concadinate {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a1[]=new int[n];
         for(int i=0;i<n;i++){
            a1[i]=s.nextInt();
        }
        int m=s.nextInt();
        int a2[]=new int [m];
         for(int i=0;i<m;i++){
            a2[i]=s.nextInt();
        }
        int res[]=new int[n+m];
        for(int i=0;i<n;i++){
            res[i]=a1[i];
        }
        for(int i=0;i<m;i++){
            res[n+i]=a2[i];
        }
        System.out.print(Arrays.toString(res));
    }
}
