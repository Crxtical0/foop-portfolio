import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int startFloor = sc.nextInt();
        int endFloor = sc.nextInt();
        int unit = sc.nextInt();
        int count = 0;
        for (int i = startFloor; i <= endFloor; i++) {
            if (i == 13) {
                continue;
            }
            System.out.printf("Floor %d: ", i);
            for (int j = 1; j <= unit; j++) {
                int unitNumber = i * 100 + j;
                System.out.print(unitNumber + " ");
                count++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + count);
    }
}