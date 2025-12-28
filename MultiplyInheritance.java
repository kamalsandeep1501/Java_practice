class Person {
    
    int age;
    Person(int age){
        this.age=age;
    }
    void display2(){
        System.out.println("Person");
        System.out.println(age);
    }
}

    
class Customer extends Person{

    
    int cusID;
    Customer(int age,int cusID) {
         super(age);
        this.cusID=cusID;
       
    }
    void display1(){
        System.out.println("Customer");
        System.out.println(age);
        System.out.println(cusID);
    }
    
}
class Perminum extends Customer {
    int price;
    Perminum(int price,int cusID,int age){
        super(age, cusID);
        this.price=price;
        this.age=age;
        this.cusID=cusID;
    }
    void display(){
        System.out.println("Perminum");
        System.out.println(age);
        System.out.println(cusID);
        System.out.println(price);
    }

    
}
public class MultiplyInheritance {
    public static void main(String[] args) {
        Perminum pc1=new Perminum(23000, 001, 21);
        Customer c1 = new Customer(25, 002);
        c1.display1();
        c1.display2();
        pc1.display2();
        pc1.display1();
        pc1.display();


        
    }
    
}
