package arrays;
public class array_reverse {
    public static void main(String[] args){
        int arr[]=input.array_input();
        int n=arr.length;
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
