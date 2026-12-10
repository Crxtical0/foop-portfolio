import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        double price = sc.nextDouble();
        double saving = sc.nextDouble();
        double savingPerWeek = saving;
        int count = 1;
        while (saving < price) {
            System.out.printf("Week %d: P%.2f%n", count, saving);
            saving = saving + savingPerWeek;
            count++;
        }
        System.out.printf("Week %d: P%.2f%n", count, saving);
        double extra = saving - price;
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f%n", name, count, extra);
    }
}