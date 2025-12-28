// import java.util.ArrayList;
// public class ListCollection {
//     public static void main(String[] args) {
//         ArrayList <Integer> lst = new ArrayList<>();
//         lst.add(10);
//         lst.add(11);
//         lst.add(12);
//         lst.add(13);
//         lst.add(14);
//         System.out.println(lst.isEmpty());

//         for(int i=0;i<lst.size();i++){
//             System.out.println(lst.get(i));
//         }

//         lst.add(0,12);
//         lst.remove(1);
//         lst.set(1,10);
//         lst.size();
//         lst.contains(10);
//     }
// }
import java.util.ArrayList;

class MyCustomClass{
    String name;
    int rollno;

    MyCustomClass(String name,int rollno){
        this.name=name;
        this.rollno=rollno;
    }
    void setName(String name){
        this.name=name;
    }
    void setRollno(int rollno){
        this.rollno=rollno;
    }
    String getName(){
        return name;
    }
    int getRollno(){
        return rollno;
    }
}
public class ListCollection {
  public static void main(String[] args) {
    ArrayList <MyCustomClass> c= new ArrayList<MyCustomClass>();

    c.add(new MyCustomClass("Kamal",25));
    c.add(new MyCustomClass("abdul",01));
    c.add(new MyCustomClass("jagan",24));
    c.add(new MyCustomClass("arul",12));

  
    for (MyCustomClass student : c) {
            System.out.println("Name: " + student.getName() + ", Roll No: " + student.getRollno());
        }
    System.out.println("Name of student 3 "+c.get(2).getName());
    c.get(2).setName("Nithis");
    System.out.println("Updated Name of student 3 "+c.get(2).getName());
    for (MyCustomClass student : c) {
            System.out.println("Name: " + student.getName() + ", Roll No: " + student.getRollno());
        }

}
}