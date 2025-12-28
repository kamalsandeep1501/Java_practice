import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int size=input.nextInt();
        int [] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        for(int num:arr){
            System.out.print(num+" ");
        }
        input.close();
    }
    
}
