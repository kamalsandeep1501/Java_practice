class A {
}
class B {
    A a = null;
    B(A a) {
        this.a = a;
        System.out.println("Creating a Class B");
    }
    B(int a) {
        System.out.println(a);
    }
}
public class Aggregation {
    public static void main(String[] args) {
        A a = new A();
        B b = new B(a);
        A c = b.a;
        System.out.println(c == a);
    }

}
