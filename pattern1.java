import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();
        char ch = (char) ('z' - (num - 1));
        for (int i = 1; i <= num; i++) {
            System.out.print(ch);
            for (int j = 1; j <= i; j++) {
                if (j > 1) {
                    System.out.print((char) (ch + 1));
                }
            }
            if (i > 1) {
                ch += 1;
            }
            System.out.println();
        }
        input.close();
    }

}
