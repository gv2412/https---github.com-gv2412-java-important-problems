import java.util.*;
class perfectsquare{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(perfect_num(n)){
            System.out.print("perfect square");
        }else{
            System.out.print("not a perfect square");
        }
    }
    public static boolean perfect_num(int n){
        for(int i=0;i<n/2;i++){
            if(i*i==n){
                return true;
            }
        }
        return false;
    }
}