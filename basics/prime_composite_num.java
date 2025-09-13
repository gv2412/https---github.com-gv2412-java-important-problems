import java.util.*;
class prime_composite_num {
    public static void main(String[] args){
        Scanner  s=new Scanner(System.in);
        int n=s.nextInt();
        System.out.println("Prime number: ");
        prime(n);
        System.out.println("Composite number: ");
        composite(n);
    }
    public static void prime(int n){
        for(int i=1;i<n;i++){
            int c=0;
            for(int j=1;j<n;j++){
                if(i%j==0){
                    c++;
                }
            }
            if(c==2){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void composite(int n){
        for(int i=1;i<n;i++){
            int c=0;
            for(int j=1;j<n;j++){
                if(i%j==0){
                    c++;
                }
            }
            if(c>2){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
}
