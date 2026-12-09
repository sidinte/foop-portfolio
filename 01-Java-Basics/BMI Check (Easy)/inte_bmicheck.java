import java.util.Scanner;

public class inte_bmicheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Weight: ");
        double weight = input.nextDouble();
        // System.out.print("Height: ");
        double heightCM = input.nextDouble();
        
        double heightM = heightCM / 100;
        double bmi = weight / (heightM * heightM);
        boolean normal = bmi >= 18.5 && bmi < 25.0;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightM);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", normal);
    }
}