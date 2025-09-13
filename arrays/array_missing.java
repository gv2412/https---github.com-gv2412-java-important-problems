package arrays;
import java.util.*;
public class array_missing {
    public static void main(String[] args){
        int arr[]=input.array_input();
        int n=arr.length;
        //one_missing(arr,n);
       multiple_missing(arr,n);
    }
    // public static void one_missing(int arr[],int n){
    //     int num=n+1;
    //     int sum=(num*(num+1))/2;
    //     int total=0;
    //     for(int a:arr){
    //         total+=a;
    //     }
    //     System.out.println("one missing number in array is : " +(sum-total));
    // }
    public static void multiple_missing(int arr[],int n){
        int m = Arrays.stream(arr).max().getAsInt();
        boolean a[]=new boolean[m+1];
        System.out.print("missing numbers are: ");
        for(int num:arr){
           a[num]=true;
        }
        for(int i=1;i<m;i++){
            if(!a[i]){
                System.out.print(i+" ");
            }
        }
    }
}
