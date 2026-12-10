import java.util.Scanner;
public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        String name = sc.nextLine();
        for (int i = 0; i < 4; i++) {
            int quarterGrade = sc.nextInt();
            total = total + quarterGrade;
        }
        String descriptor;
        String remarks = "Failed";
        String honor = "None";
        double finalAvg = total / 4.0;
        if (finalAvg >= 90) {
            descriptor = "Outstanding";
        } else if (finalAvg >= 85) {
            descriptor = "Very Satisfactory";
        } else if (finalAvg >= 80) {
            descriptor = "Satisfactory";
        } else if (finalAvg >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
        if (finalAvg >= 75) {
            remarks = "Passed";
        }
        if (finalAvg >= 98) {
            honor = "With Highest Honors";
        } else if (finalAvg >= 95) {
            honor = "With High Honors";
        } else if (finalAvg >= 90) {
            honor = "With Honors";
        }
        System.out.printf("Name: %s%nAverage: %.2f%nDescriptor: %s%nRemarks: %s%nHonor: %s%n", name, finalAvg, descriptor, remarks, honor);
    }
}