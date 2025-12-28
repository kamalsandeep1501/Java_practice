class A{
    A(){
        System.out.println("class A without param");
    }
    A(int a){
        this();
        System.out.println("class A with param");
    }
}
class B extends A{
    B(){
        super(10);        System.out.println("class B without param");
    }
}
public class ChainingConstructor {
    public static void main(String[] args) {
        B b= new B();
        
    }
    
}
