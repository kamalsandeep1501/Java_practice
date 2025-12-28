import java.util.Scanner;
//""
public class TwoDimensionalArrayPractice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] []arr = new int[3][3];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j]=input.nextInt();
            }
        }

         for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if((i+j==arr[0].length-1)){
                    System.out.print(arr[i][j]+" ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
         }
    }
}
