import java.util.Scanner;

public class inte_fare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Passenger Type: ");
        char passenger = input.next().charAt(0);
        
        final double minFare = 13.00;
        final double discount = 0.20;
        double fare;
        
        if (passenger == 'S') {
            System.out.println("Passenger: Student");
            fare = minFare - minFare * discount;
        } else if (passenger == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = minFare - minFare * discount;
        } else if (passenger == 'P') {
            System.out.println("Passenger: PWD");
            fare = minFare - minFare * discount;
        } else {
            System.out.println("Passenger: Regular");
            fare = minFare;
        }
        
        System.out.printf("Fare: P%.2f %n", fare);
    }
}