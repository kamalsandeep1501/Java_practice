class A{
    private static A a=null;
    static int count=0;
    private A(){
        System.out.println("Hello from A");
        
    }
    public static A getA(){
        count+=1;
        if(a==null){
            System.out.println("Creating an Object");
            a=new A();
        }
        return a;
    }
    public void display(){
        System.out.println("Hello World!");
    }
    public static int Count(){
        return count;
    }

}
public class SingletonClass {
    public static void main(String[] args) {
        A a=A.getA();
        A b=A.getA();
        System.out.println(A.Count());
        if(a==b){
            System.out.println("Same "+a+" "+b);
        }
        else{
            System.out.println("Different");
        }

        
    }
    
}
