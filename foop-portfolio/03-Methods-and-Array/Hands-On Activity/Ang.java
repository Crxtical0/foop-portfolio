import java.util.Scanner;


public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[] = new int[5];
        for (int i = 0; i < 5; i++) {
            num[i] = sc.nextInt();
        }
        System.out.println("Your favorite numbers are:");
        for (int j = 0; j < 5; j++) {
            System.out.printf("Number %d: %d%n", j+1, num[j]);
        }
    }
}