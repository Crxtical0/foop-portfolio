import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double COST = 285.0;
        int shirtCount = scanner.nextInt();
        scanner.nextLine(); //clear leftover
        String name = scanner.nextLine();
        char size = scanner.next().charAt(0);
        double amountPaid = scanner.nextDouble();
        int packsOf5 = shirtCount / 5;
        int looseShirts = shirtCount % 5;
        double totalCost = shirtCount * COST;
        double balance = totalCost - amountPaid;
        int percentPaid = (int)((amountPaid / totalCost)*100);
        boolean fullyPaid = amountPaid >= totalCost;
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b%n", name, size, shirtCount, packsOf5, looseShirts, totalCost, amountPaid, balance, percentPaid, fullyPaid);
    }
}