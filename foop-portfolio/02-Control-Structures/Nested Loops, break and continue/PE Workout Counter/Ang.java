import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exercise = sc.nextLine();
        int set = sc.nextInt();
        int rep = sc.nextInt();
        
        System.out.println("Exercise: " + exercise);
        for (int i = 1; i <= set; i++) {
            System.out.print("Set " + i + ":");
            for (int j = 1; j <= rep; j++) {
                System.out.print(" " + j);
            }
            System.out.println("");
        }
        System.out.println("Total Reps: " + (rep * set));
    }
}