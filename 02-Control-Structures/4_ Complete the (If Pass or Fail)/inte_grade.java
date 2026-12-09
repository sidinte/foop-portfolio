import java.util.Scanner;

public class inte_grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Grade: ");
        int grade = input.nextInt();
        
        System.out.printf("Name: %s %n", name);
        System.out.printf("Grade: %d %n", grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Remarks: Failed");
        }
    }
}