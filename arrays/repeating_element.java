package arrays;

public class repeating_element {
    public static void main(String[] args){
        int arr[]=input.array_input();
        System.out.print("METHOD-1: Brute force\n");
        repeating_element1(arr);
        System.out.print("\nMETHOD-1: frequecy array\n");
        repeating_element2(arr);
    }    
    public static void repeating_element1(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=i;j<n;j++){
                if(arr[i]==arr[j]){
                    c++;
                }
            }
            if(c==2){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static void repeating_element2(int arr[]){
        int n=arr.length;
        int freq[]=new int [100];
        for(int num:arr){
            freq[num]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]>1){
                System.out.print(i+" ");
            }
        }
    }
}
