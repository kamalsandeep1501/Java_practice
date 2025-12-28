import java.util.Scanner;

public class ArmstrongNumber {
    static int pow(int rem,int size){
        int pow=1;
         for(int j=0;j<size;j++){
                pow=pow*rem;
            }
            return pow;
    }
    static int count(int num){
        int count=0;
        while (num>0) {
            count++;
            num/=10;
            
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the starting number");
        int st=input.nextInt();
        System.out.println("Enter the ending number ");
        int end=input.nextInt();
        System.out.printf("Amstrong number from %d to %d: \n",st,end);
        for(int i=st;i<=end;i++){
            int num=i,sum=0;
            int orginal=num;
            int size=count(num);
        while(num>0){
            int rem=num%10;
            sum+=pow(rem, size);
            num/=10;
        }
        if(orginal==sum){
          System.out.println(i);
        }
        }
        input.close();
    }
    
}
