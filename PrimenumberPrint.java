import java.util.Scanner;

public class PrimenumberPrint {
    static boolean prime(int num){
        if(num<2){
            return false;
        }
        for(int i=2;i<num/2;i++){
            if(num%i==0){
                return false;
            }
           
        }
         return true;

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the starting number");
        int st=input.nextInt();
        System.out.println("Enter the ending number ");
        int end=input.nextInt();
        System.out.printf("Prime number from %d to %d: \n",st,end);
        for(int i=st;i<+end;i++){
        if(prime(i)){
            System.out.println(i);
        }
    }
    input.close();
    
}
}