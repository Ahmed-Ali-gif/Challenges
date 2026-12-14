import java.util.Scanner;
public class Challenge4_multiplication_table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int num = scanner.nextInt();
        System.out.printf("Your number is: %d",num);
        System.out.println();

        for(int i = 1; i<= 10; i++){
            int inc = i;
            int calc = num * inc;
            System.out.printf("%d * %d = %d%n",num,inc,calc);
        }
        scanner.close();
    }
}
