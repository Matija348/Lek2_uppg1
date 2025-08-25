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
