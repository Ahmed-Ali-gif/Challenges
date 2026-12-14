import java.util.Scanner;
public class Challenge2_Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the given numbers");
        int numOne = scanner.nextInt();
        int numTwo = scanner.nextInt();
        System.out.printf("Number one: %d",numOne);
        System.out.printf("Number two: %d",numTwo);
        System.out.printf("Option1: Addition, Option2: Subtract, Option3: Multiply, Option4: Division");
        System.out.println("Enter the one option in numbers");
        int option = scanner.nextInt();
        switch(option){
            case 1:
                 System.out.println(numOne + numTwo);
            break;
            case 2:
                 System.out.println(numOne - numTwo);
            break;
            case 3:
                 System.out.println(numOne * numTwo);
            break;
            case 4:
                 System.out.println(numOne / numTwo);
            break;
        }

    }
}
