import java.util.Scanner;

public class handson_inte {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] faveNumbers = new int[5];
        for (int i = 0; i < 5; i++) {
            faveNumbers[i] = input.nextInt();
        }
        
        System.out.println("Your favorite numbers are: ");
        for (int i = 0; i < 5; i++) { 
            System.out.println("Number " + (i + 1) + ": " + faveNumbers[i]);
        }
    }
}