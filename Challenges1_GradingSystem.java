import java.util.Scanner;
public class Challenges1_GradingSystem{
    public static void main(String[] args){
        // Taking input as int from User;
        System.out.println("Enter yours obtained marks");
        Scanner scanner = new Scanner(System.in);
        int marks = scanner.nextInt();
        // Adding The actual descion making tree
        if(marks > 90){
            System.out.println("Grade A");
        } else if(marks > 80 && marks <= 90){
            System.out.println("Grade B");
        } else if(marks > 70 && marks <= 80){
            System.out.println("Grade C");
        } else if(marks > 60 && marks <= 70){
            System.out.println("Grade D");
        } else{
            System.out.println("Your are Fail!");
        }
    }
}