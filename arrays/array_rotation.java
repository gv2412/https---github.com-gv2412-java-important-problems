package arrays;
import java.util.*;
public class array_rotation {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int arr[]=input.array_input();
        int n=arr.length;
        int k=s.nextInt();
        System.out.print("Left rotation:\n");
        right_rotation(arr,n,k);
        System.out.print("\nRight rotation:\n");
        left_rotation(arr,n,k);
    }
    public static void right_rotation(int arr[],int n,int k){
        int res[]=new int[n];
        for(int i=0;i<n;i++){
            res[(k+i)%n]=arr[i];
        }
        System.out.print(Arrays.toString(res));
    }
    public static void left_rotation(int arr[],int n,int k){
        int res[]=new int[n];
        for(int i=0;i<n;i++){
            res[i]=arr[(k+i)%n];
        }
        System.out.print(Arrays.toString(res));
    }
}
