package arrays;
public class unique_element {
    public static void main(String[] args){
        int arr[]=input.array_input();
        System.out.print("METHOD-1: Brute force\n");
        unique_element1(arr);
        System.out.print("\nMETHOD-2: frequecy array\n");
        unique_element2(arr);
    }
    public static void unique_element1(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<n;j++){
                if(arr[i]==arr[j]&&i!=j){
                    c++;
                }
            }
            if(c==0){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static void unique_element2(int arr[]){
        int n=arr.length;
        int freq[]=new int[100];
        for(int num:arr){
            freq[num]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                System.out.print(i+" ");
            }
        }
    }
}
