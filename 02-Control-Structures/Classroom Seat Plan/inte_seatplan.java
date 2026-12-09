import java.util.Scanner;

public class inte_seatplan {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int numRows = input.nextInt();
        System.out.print("Number of seats per row: ");
        int seatsRow = input.nextInt();
        
        int seat = 1;
        
        for (int row = 1; row <= numRows; row++) {
            System.out.printf("Row %d: ", row);
            for (int col = 1; col <= seatsRow; col++) {
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        
        int totalSeats = numRows * seatsRow;
        
        System.out.printf("Total Seats: %d %n", totalSeats);
    }
}