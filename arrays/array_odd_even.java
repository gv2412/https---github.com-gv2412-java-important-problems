package arrays;
public class array_odd_even {
    public static void main(String[] args){
        int arr[]=input.array_input();
        int c1=0;
        int c2=0;
        for(int num:arr){
            if(num%2==0){
                System.out.println(num+" is even");
                c1++;
            }else{
                System.out.println(num+" is odd");
                c2++;
            }
        }
        System.out.println("even count: "+c1);
        System.out.println("Odd count: "+c2);
    }
}
