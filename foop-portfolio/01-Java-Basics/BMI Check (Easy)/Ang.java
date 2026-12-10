import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25;
        String name = scanner.nextLine();
        double weight = scanner.nextDouble();
        double height = scanner.nextDouble() / 100;
        double bmi = weight / (height * height);
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b%n", name, weight, height, bmi, normal);
    }
}