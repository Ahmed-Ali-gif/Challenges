public class Challenge6_GradeSystemMethod {
    // Grading Marks
    public static String gradingSystem(int val){
        if(val > 90){
            return "A";
        } else if(val < 90 && val > 80){
            return "B";
        } else if(val < 80 && val > 70){
            return "C";
        } else if(val < 70 && val > 60){
            return "D";
        } else{
            return "F";
        }
    }
    public static void main(String[] args){
        System.out.println(gradingSystem(41));
    }
}
