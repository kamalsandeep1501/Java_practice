class A{
    void display(){
        System.out.println("Display A");
    }
    void displayA(){
        System.out.println("A");
    }
}
interface B {
    void display();

}
class C extends A implements B{

    public void display(){
        System.out.println("Display C");
    }
    
}
public class Interface1 {
    public static void main(String[] args) {
        
    }
    
}
