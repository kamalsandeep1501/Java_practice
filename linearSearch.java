import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size=input.nextInt();
        int [] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        int k=input.nextInt();
        boolean found=false;
        for(int i=0;i<size;i++){
            if(arr[i]==k){
                found=true;
                break;

            }
        }
        if(found){
            System.out.println( "Found");
        }
        else{
            System.out.println("Not Found");
        }
        input.close();
    }
    
}
