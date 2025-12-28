abstract class A {
    int a=100;
    abstract void add();
    void printing(){
        System.out.println(a);
    } 
}
class B extends A{
    int a=1000;
    void add(){
        System.out.println(a);
    }
    void print(){
        System.out.println(a);
    }
}
public class Abstraction {
    public static void main(String[] args) {
        A b= new B();
        System.out.println(b.a);
        b.add();
    }
    
}

