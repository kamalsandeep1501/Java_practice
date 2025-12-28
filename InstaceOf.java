class Animal{
    void sound(){
        System.out.println("Animal Sound");
    }
}
class Dog extends Animal   {
    void sound(){
        System.out.println("Dog Sound");
    }
}
public class InstaceOf {
    public static void main(String[] args) {
        Dog d= new Dog();
        Animal a= new Dog();
        a.sound();
        System.out.println(a instanceof Dog);
        System.out.println(d instanceof Dog);
        System.out.println(a instanceof Animal);
    }
    
}
