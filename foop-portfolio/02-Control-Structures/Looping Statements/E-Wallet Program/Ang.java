import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double startingBalance = sc.nextDouble();
        boolean status = true;
        double currentBalance = startingBalance;
        while (status == true) {
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    double cashIn = sc.nextDouble();
                    currentBalance = currentBalance + cashIn; 
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, currentBalance);
                    break;
                case 2:
                    double payment = sc.nextDouble();
                    if (currentBalance >= payment) {
                        currentBalance = currentBalance - payment;
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                        break;
                    }
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, currentBalance);
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", currentBalance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    status = false;
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        System.out.printf("Final Balance: P%.2f%n", currentBalance);
    }
}