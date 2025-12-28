class A{
    int a=10;
    public static void print(){
        System.out.println("printing in A");
    }
}
class B extends A{
    int a=100;
    public static void print(){
        System.out.println("Printing in B");
    }

}
public class HidingClass {
    public static void main(String[] args) {
        A b = new B();
        System.out.println(b.a);
        b.print();

        
    }
    
}
