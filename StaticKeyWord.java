class Company  {
    static int count;
    String name;
    int id;
    int salary;
    Company(String name,int id,int salary){
        count++;
        this.name=name;
        this.id=id;
        this.salary=salary;

    }
    void displayDetail(){
        System.out.println("Employee Detail");
        System.out.println("Name: "+name);
        System.out.println("ID: "+id);
        System.out.println("Salary: "+salary);
        System.out.println();
    }
    static int employeeCount(){
        return count;
    }
}

public class StaticKeyWord {

    public static void main(String[] args) {
        Company c1 = new Company("John", 001, 25000);
        Company c2 = new Company("Wike", 002, 30000);
        c1.displayDetail();
        c2.displayDetail();
        System.out.println("Number of employee in the company: "+Company.employeeCount());
    }
}