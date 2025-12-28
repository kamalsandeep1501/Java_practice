import java.util.Scanner;

public class countEvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size=input.nextInt();
        int [] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        int countEven=0;
        int countOdd=0;
        for(int i=0;i<size;i++){
            if(arr[i]%2==0){
                countEven++;
            }
            else{
                countOdd++;
            }
        }
        System.out.println("Even count "+countEven);
        System.out.println("Odd "+countOdd);
        input.close();
    }
    
}
