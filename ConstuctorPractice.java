class Car {
    String brand;
    String model;
    int price;
    Car(){
        brand="unknown";
        model="unknown";
        price=0;
    }
    Car(String brand,String model,int price){
        this.brand=brand;
        this.model=model;
        this.price=price;
    }
    void displayDetail(){
        System.out.println("Brand Name "+brand);
        System.out.println("Model Name "+model);
        System.out.println("Price "+price);
    }
    
}
class Bank {
    int balance;
    Bank(){
        this.balance=1000;
    }
    Bank(int balance){
        this.balance=balance;
    }
    void displayBalance(){
        System.out.println("Bank balance: "+balance);
    }
    void credit(int money){
        this.balance=balance+money;
        System.out.println("Balance "+balance);

        
    }
    void debit(int money){
         if(balance>money){
            this.balance=balance-money;
            System.out.println("Balance "+balance);
        }
        else{
            System.out.println("insufficient Balance "+balance);
        }
    } 
}
public class ConstuctorPractice {
    public static void main(String[] args) {
        Car c1=new Car();
        Car c2 = new Car("BMW","A12",120000);
        c1.displayDetail();
        c2.displayDetail();
        Bank b1= new Bank();
        b1.displayBalance();
        Bank b2 = new Bank(2000);
        b2.displayBalance();
        b2.credit(500);
        b2.debit(1500);


        
    }
}