import java.util.Scanner;

public class inte_turon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int schoolDays = input.nextInt();
        
        final double turonPrice = 15.00;
        final int pieces = 120;
        int soldOut = 0;
        int totalPieces = 0;
        
        for (int day = 1; day <= schoolDays; day++) {
            int turonSold = input.nextInt();
            System.out.println("Day " + day + ": " + turonSold + " pieces");
            totalPieces = totalPieces + turonSold;
            if (turonSold >= pieces) {
                soldOut++;
            }
        }
        
        double totalSales = totalPieces * turonPrice;
        double average = (double) totalPieces / schoolDays;
        
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales:  P%.2f %n", totalSales);
        System.out.printf("Average per Day:  %.2f %n", average);
        System.out.println("Sold-Out Days: " + soldOut);
    }
}