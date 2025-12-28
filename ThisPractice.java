class Bank {
    int balance;
    int account;
    Bank(int balance,int account){
        this.balance=balance;
        this.account=account;
    }
    void displayBalance(){
        System.out.println("Bank balance: "+balance);
        System.out.println();
    }
    void displayDetail(){
        System.out.println("Bank Detail");
        System.out.println("Account Number "+account);
        System.out.println("Bank balance "+balance);
        System.out.println();
    }
    void credit(int money){
        this.balance=balance+money;
        System.out.println("Balance "+balance);
        System.out.println();

        
    }
    void debit(int money){
         if(balance>money){
            this.balance=balance-money;
            System.out.println("Balance "+balance);
            System.out.println();
        }
        else{
            System.out.println("insufficient Balance "+balance);
            System.out.println();
        }
    } 
}
public class ThisPractice {
    public static void main(String[] args) {
        Bank b1= new Bank(1000,001);
        Bank b2 = new Bank(2000,002);
        b1.displayDetail();
        b2.displayDetail();
        
    }
    
}
