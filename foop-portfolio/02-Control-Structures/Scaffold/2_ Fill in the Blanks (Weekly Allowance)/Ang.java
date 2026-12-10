import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        double weekAllowance = sc.nextDouble();
        
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f%n", name, weekAllowance, (double)weekAllowance / 5);
    }
}