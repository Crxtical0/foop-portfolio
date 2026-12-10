import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int personCount = scanner.nextInt();
        int totalTime = scanner.nextInt();
        int budget = scanner.nextInt();
        double boatFare = (personCount * 30)*2;
        double entranceFee = personCount * 150;
        double cottage = 1500;
        int travelHours = totalTime / 60;
        double totalCost = (boatFare + entranceFee + cottage);
        double perPerson = (double)totalCost / personCount;
        int travelMinutes = totalTime % 60;
        boolean withinBudget = budget >= perPerson;
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%nGroup Size: %d%n", name, personCount);
        System.out.printf("%-14s%12s%n", "Item", "Amount(P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", totalCost);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.println("Travel Time: " + travelHours + " hr " + travelMinutes + " min");
        System.out.printf("%-14s%b%n", "Within Budget", withinBudget);

    }
}