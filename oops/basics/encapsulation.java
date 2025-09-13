package oops.basics;
class employee{
    private String name;
    public void getname(String n){
        name=n;
    }
    public String display(){
        return name;
    }
}
public class encapsulation {
    public static void main(String[] args){
        employee a =new employee();
        a.getname("vignesh");
        System.out.print("name: "+a.display());
    }
}
