import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        double cashGiven = sc.nextDouble();
        
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f%n", (price * quantity), cashGiven, cashGiven - (price * quantity));
    }
}