import java.util.Scanner;

public class gradeclassification_inte {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many grades will you input? ");
        int numGrades = input.nextInt();
        
        int pass = 0;
        int fail = 0;
        int[] grades = new int[numGrades];
        for (int i = 0; i < numGrades; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = input.nextInt();
            
            if (grades[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.println("Results: ");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
    }
}