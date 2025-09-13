package arrays;
import java.util.*;
public class array_sort {
    public static void main(String [] args){
        int arr[]=input.array_input();
        int n=arr.length;
        sort_inbuild(arr);
        sort_twopointer(arr,n);
    }

    public static void sort_inbuild(int arr[]){
        System.out.println("Array sort using inbuild function: ");
        Arrays.sort(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
        System.out.println();
    }

    public static void sort_twopointer(int arr[],int n){
        System.out.println("Array sort using two pointers: ");
        int s=0;
        int e=n-1;
        while(s<e){
            if(arr[s]<arr[e]){
                e--;
            }
            else{
                int temp=arr[s];
                arr[s]=arr[e];
                arr[e]=temp;
                s++;
                e--;
            }
        }
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
