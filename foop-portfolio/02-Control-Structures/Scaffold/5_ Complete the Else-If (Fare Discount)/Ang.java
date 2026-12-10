import java.util.Scanner;

public class Ang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        char passengerType = sc.next().charAt(0);
        
        double fare = 13;
        String type = "";
        double baseDiscount = 0.8;
        switch(passengerType) {
            case 'S':
                type = "Student";
                break;
            case 'C':
                type = "Senior Citizen";
                break;
            case 'P':
                type = "PWD";
                break;
            case 'R':
                type = "Regular";
                baseDiscount = 1;
                break;
            default:
                baseDiscount = 1;
                
        }
        System.out.printf("Passenger: %s%nFare: P%.2f%n", type, (fare * baseDiscount));
    }
}