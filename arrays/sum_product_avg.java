package arrays;
public class sum_product_avg {
    public static void main(String[] args){
        int arr[]=input.array_input();
        int n=arr.length;
        normal_method(arr,n);
    }
    public static void normal_method(int arr[],int n){
        int sum=0;
        int pro=1;
        int avg=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            pro*=arr[i];
        }
        System.out.println("sum: "+sum);
        System.out.println("product: "+pro);
        System.out.println("average: "+sum/n);
    }
}
