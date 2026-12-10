import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double PRICE = 15;
        int soldOut = 0;
        int count = sc.nextInt();
        int total = 0;
        double totalSales = 0;
        for (int i = 1; i <= count; i++) {
            int pieces = sc.nextInt();
            System.out.printf("Day %d: %d pieces%n", i, pieces);
            total = total + pieces;
            totalSales = totalSales + PRICE * pieces;
            if (pieces >= 120)
                soldOut++;
        }
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d%n", total, totalSales, (double)total / count, soldOut);
    }
}