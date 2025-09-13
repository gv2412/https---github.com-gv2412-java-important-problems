package arrays;
import java.util.Scanner;
class input {
    static Scanner s=new Scanner(System.in);
    public static int[] array_input(){
        int n=s.nextInt();
        int arr1[]=new int [n];
        for(int i=0;i<n;i++){
            arr1[i]=s.nextInt();
        }
        return arr1;
    }
    public static int[] extra_array_input(){
        int n=s.nextInt();
        int arr2[]=new int [n];
        for(int i=0;i<n;i++){
            arr2[i]=s.nextInt();
        }
        return arr2;
    }
}
