package arrays;
public class nth_largest_smallest_num {
    public static void main(String[] args){
        int arr[]=input.array_input();
        int min=minimum(arr);
        int max=maximum(arr);
        System.out.println("minimum value: "+min);
        System.out.println("Maximum value: "+max);
    }
    public static int minimum(int arr[]){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public static int maximum(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
}
