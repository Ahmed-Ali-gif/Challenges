import java.util.Scanner;
public class Challenge2_LogginAttempts {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
         String CORRECT_PASSWORD = "12";
        int i = 1;
        String user_inpt = scanner.nextLine();
        do{
            if(user_inpt == CORRECT_PASSWORD){
                System.out.println("Incorrect Password");
            } else{
                System.out.println("Login Successful");
            }
            i++;
        } while(i <= 3);
    }
}
