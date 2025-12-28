import java.util.Scanner;

public class maxnum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any three number");
        int num1 = input.nextInt();
        int num2=input.nextInt();
        int num3=input.nextInt();
        if(num1>num2)
        {
            if(num1>num3)
            {
                System.out.println("Max "+num1);
            }
            else
            {
                System.out.println("Max "+num3);
            }
            
        }
        else{
            System.out.println("Max "+num2);
        }
        if(num1<num2)
        {
            if(num1<num3)
            {
                System.out.println("Min "+num1);
            }
            else
            {
                System.out.println("Min "+num3);
            }
            
        }
        else{
            System.out.println("Min "+num2);
        }
        
        input.close();
        
    }
    
}
