import java.util.Scanner;

public class inte_report {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("1st Quarter: ");
        double first = input.nextDouble();
        System.out.print("2nd Quarter: ");
        double second = input.nextDouble();
        System.out.print("3rd Quarter: ");
        double third = input.nextDouble();
        System.out.print("4th Quarter: ");
        double fourth = input.nextDouble();
        
        double averageGrade = (first + second + third + fourth) / 4;
        
        String descriptor;
        if (averageGrade >= 90) {
            descriptor = "Outstanding";
        } else if (averageGrade >= 85) {
            descriptor = "Very Satisfactory";
        } else if (averageGrade >= 80) {
            descriptor = "Satisfactory";
        } else if (averageGrade >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
        
        String remarks;
        if (averageGrade >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        String honors;
        if (averageGrade >= 98) {
            honors = "With Highest Honors";
        } else if (averageGrade >= 95) {
            honors = "With High Honors";
        } else if (averageGrade >= 90) {
            honors = "With Honors";
        } else {
            honors = "None";
        }
        
        System.out.printf("Name: %s %n", name);
        System.out.printf("Average: %.2f %n", averageGrade);
        System.out.printf("Descriptor: %s %n", descriptor);
        System.out.printf("Remarks: %s %n", remarks);
        System.out.printf("Honor: %s %n", honors);
    }
}