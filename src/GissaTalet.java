import java.util.Scanner;
import java.util.Random;

public class GissaTalet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        int hemligtTal = rand.nextInt(10) + 1; // Slumpar tal mellan 1–10
        int forsok = 3;
        boolean rattGissat = false;

        System.out.println("Jag har valt ett tal mellan 1 och 10. Du har 3 försök att gissa!");
        
        for (int i = 1; i <= forsok; i++) {
            System.out.print("Försök " + i + ": Skriv in din gissning: ");
            int gissning = scanner.nextInt();

            if (gissning == hemligtTal) {
                System.out.println("Rätt! Du gissade talet på " + i + " försök.");
                rattGissat = true;
                break;
            } else if (gissning < hemligtTal) {
                System.out.println("Fel! Talet är större.");
            } else {
                System.out.println("Fel! Talet är mindre.");
            }
        }

        if (!rattGissat) {
            System.out.println("Tyvärr! Du gissade inte rätt. Talet var: " + hemligtTal);
        }

        scanner.close();
    }
}
