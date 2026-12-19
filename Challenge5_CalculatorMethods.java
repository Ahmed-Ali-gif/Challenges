public class Challenge5_CalculatorMethods {
    //  Add
    public static int add(int a, int b){
        return a + b;
    }
    // Sub
    public static int sub(int a, int b){
        return a - b;
    }
    // Multiplication
    public static int mul(int a, int b){
        return a * b;
    }
    // Division
    public static int division(int a, int b){
        // zero handling
        if(b == 0) return 0;
        return a / b;
    }
    
    public static void main(String [] args){

    }
}
