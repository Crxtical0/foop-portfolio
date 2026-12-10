import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        int total = 0;
        int goalDays = 0;
        for (int i = 1; i <= count; i++) {
            int steps = sc.nextInt();
            System.out.printf("Day %d: %d steps%n", i, steps);
            total += steps;
            if (steps >= 10000) {
                goalDays++;
            }
        }
        double average = (double)total / count;
        System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d%n", total, average, goalDays);
    }
}