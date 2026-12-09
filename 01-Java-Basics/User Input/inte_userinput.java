import java.util.Scanner;

public class inte_userinput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double writtenWork = input.nextDouble();
        System.out.print("Performance Task: ");
        double performanceTask = input.nextDouble();
        
        double beforeExam = (writtenWork * 0.20) + (performanceTask * 0.50);
        double scoreNeeded = (75 - beforeExam) / 0.30;
        double highestGrade = (100 * 0.30) + beforeExam;
        
        System.out.printf("Name: %s %n", name);
        System.out.printf("Written Work: %.2f %n", writtenWork);
        System.out.printf("Performance Task: %.2f %n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f %n", beforeExam);
        System.out.printf("Exam Score Needed: %.2f %n", scoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f", highestGrade);
    }
}