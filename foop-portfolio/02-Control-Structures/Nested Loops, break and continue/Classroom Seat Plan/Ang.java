import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int seat = 1;
        for (int i = 1; i <= row; i++) {
            System.out.print("Row " + i + ":");
            for (int j = 1; j <= column; j++) {
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        System.out.printf("Total Seats: %d%n", seat - 1);
    }
}