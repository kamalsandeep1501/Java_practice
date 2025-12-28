import java.util.Scanner;
class Circle{
        double radius;
        double area(double radius){
            return 3.14*radius*radius;
        }
        double perimeter(double radius){
            return 3.14*2*radius;
        }
    }

class  Rectangle {
    int l;
    int b;
    int area(){
        return l*b;
    }
    int perimeter(){
        return 2*(l+b);
    }

    
}
public class classPractice {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        input.close();
        Circle c=new Circle();
        System.out.println("Area of cirle "+c.area(2.32));
        System.out.println("Parameter of Circle "+c.perimeter(2.32));
        Rectangle r=new Rectangle();
        r.l=10;
        r.b=10;
        System.out.println("Area of a Rectangle "+r.area());
        System.out.println("Parameter of Rectangle "+r.perimeter());
    } 
}