import java.util.Scanner;

public class inte_meal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Meal Number: ");
        int mealNumber = input.nextInt();
        System.out.print("Quantity: ");
        int quantity = input.nextInt();
        
        String meal;
        double price;
        
        switch (mealNumber) {
            case 1: 
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3: 
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
                meal = "Invalid meal number.";
        }
        
        if (mealNumber < 1 || mealNumber > 4) {
            System.out.println("Invalid meal number.");
        } else {
            double totalCost = price * quantity;
            System.out.printf("Meal: %s %n", meal);
            System.out.printf("Price: P%.2f %n", price);
            System.out.printf("Quantity: %d %n", quantity);
            System.out.printf("Total: P%.2f %n", totalCost);
        }
    }
}