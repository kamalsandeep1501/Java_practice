import java.util.*;
class Student{
    String name;
    int age;
    Student(){
       Scanner input = new Scanner(System.in);
       System.out.println("Enter the Name: ");
       this.name=input.nextLine();
       System.out.println("Enter the Age: ");
       this.age=input.nextInt();
       input.nextLine();
    }
    void display(){

        System.out.println("Name of the student :"+name);
        System.out.println("Age of the Student :"+age);
    }
    void setName(String name){
        this.name=name;
    }
    void setAge(int age){
        this.age=age;
    }
}
public class MapPractice2 {
    public static void main(String[] args) {
        Map<Integer,Student> map = new HashMap<>();
        for(int i=1;i<=2;i++){
            System.out.println("Enter the Student detail for Student "+i);
            map.put(i,new Student());
        }
        System.out.println(map);
       
        
    }
    
}
