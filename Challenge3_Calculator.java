import java.util.Scanner;
public class Challenge3_Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the given numbers");
        int numOne = scanner.nextInt();
        int numTwo = scanner.nextInt();
        System.out.printf("Number one: %d",numOne);
        System.out.println("");
        System.out.printf("Number two: %d",numTwo);
        System.out.println("");
        System.out.println("Option1: Addition, Option2: Subtract, Option3: Multiply, Option4: Division");
        System.out.println("Enter the one option in numbers");
        int option = scanner.nextInt();
        switch(option){
            case 1:
                int addNum = numOne + numTwo;
                 System.out.printf("Addition Numbers: %d",addNum);
            break;
            case 2:
                int subNum = numOne - numTwo;
                 System.out.printf("Subtraction of Numbers: %d",subNum);
            break;
            case 3:
                int mulNum = numOne * numTwo;
                 System.out.printf("Multiplication of Numbers: %d",mulNum);
            break;
            case 4:
                if(numTwo == 0){
                    System.out.println("Invalid number, cannot divide");
                    break;
                }
                int divNum = numOne / numTwo;
                 System.out.printf("Division of Numbers: %d",divNum);
            break;
            default:
                System.out.println("Invalid value");
        }
    }
}
