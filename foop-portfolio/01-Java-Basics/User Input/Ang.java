import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = scanner.nextLine();
        double writtenWork = scanner.nextDouble();
        double performanceTask = scanner.nextDouble();
        double writtenWorkWeight = writtenWork * 0.2;
        double performanceTaskWeight = performanceTask * 0.5;
        double beforeExam = performanceTaskWeight + writtenWorkWeight;
        double examNeeded = (75 - (writtenWorkWeight + performanceTaskWeight))/ 0.3;
        double highestPossible = (writtenWorkWeight + performanceTaskWeight + 30);
        System.out.printf("Name: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f%n", fullName, writtenWork, performanceTask, beforeExam, examNeeded, highestPossible);
        
}
}