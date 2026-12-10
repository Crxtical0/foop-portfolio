public class Ang {
    public static void main(String[] args) {
        int seconds = 4000;
        double totalMinutes = 4000.0 / 60.0;
        int minutes = (int)totalMinutes % 60;
        int hours = (int)totalMinutes / 60;
        double finalSeconds = (totalMinutes - (hours * 60.0) - minutes)*60.0;
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        double average = (score1 + score2 +score3)/3.0;
        boolean even = 4000 % 2 == 0;
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + (int)finalSeconds + " sec");
        System.out.println("Average of " + score1 + ", " + score2 + ", " + score3 +" = " + average);
        System.out.println("Is " + seconds + " even? " + even);
    }
}