
interface A   {
    int a=10;
    void add();
    public default void sub(){
        System.out.println("Subractig....");
    }
}
class B implements A {
    int a=100;
    public void add(){
        System.out.println("I am Alive "+A.a);
    }
    public void sub(){
        System.out.println("New Subracting..");
    }
}

public class Interface {
    public static void main(String[] args) {
        A b= new B();
        b.add();
        System.out.println(A.a);
        b.sub();
    
    }
    
}
