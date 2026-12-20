class BankAccount{
    double accountBalance;
    static String banckName = "Al-Habib Bank";

    // Withdraw Method
    public void withdraw(double val){
        if(val <= 0 || val > this.accountBalance){
            System.out.println("Invalid Balance");
        }else{
            this.accountBalance -= val;
            System.out.println("Your balance is deducted Successfully");
            System.out.println(this.accountBalance);
        }
        
    }
    // Depsoit balance
    public void depositBalance(double val){
        if(val <= 0){
            System.out.println("Invalid value");
        }else{
             this.accountBalance += val;
             System.out.println("Your balance is added Successfully");
            System.out.println(this.accountBalance);
        }
       
    }

}
public class Challenge7_BankAccount {
    public static void main(String [] args){
        BankAccount b1 = new BankAccount();
        b1.depositBalance(50);
        b1.withdraw(30);
    } 
}
