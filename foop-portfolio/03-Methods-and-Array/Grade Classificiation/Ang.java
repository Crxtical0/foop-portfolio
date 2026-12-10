import java.util.Scanner;
public class Ang{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int count = sc.nextInt();
        int passCount = 0;
        int failCount = 0;
        int gradeArray[] = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.println("Enter grade " + (i+1) + ": ");
            gradeArray[i] = sc.nextInt();
            if (gradeArray[i] >= 75) {
                passCount++;
            } else
                failCount++;
        }
        System.out.println("Results:");
        System.out.printf("Pass: %d%nFail: %d%n", passCount, failCount);
}
}