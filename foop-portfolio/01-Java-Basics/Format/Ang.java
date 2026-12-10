public class Ang {
    public static void main(String[] args) {
        int mountainHeight = 2954;
        String mountainName = "Mount Apo";
        double feetConversion = 3.28084;
        double convertedHeight = mountainHeight * feetConversion;
        System.out.printf("Mountain: %s%nHeight: %d meters %nHeight in feet: %.2f%n", mountainName, mountainHeight, convertedHeight);
    }
}