import java.util.Scanner;

public class Activity2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---------------------------------");
        System.out.println("       CINEMA TICKET SYSTEM");
        System.out.println("---------------------------------");

        // Select screening format
        System.out.println("Select Format (1: REGULAR, 2: 3D, 3: IMAX): ");
        int format = sc.nextInt();

        // Enter screening hour
        System.out.println("Enter Screening Hour (24-Hour Format, e.g., 18): ");
        int hour = sc.nextInt();

        String screeningFormat;
        double basePrice;
        double peakHourFee = 0;

        // Determine format and base price
        switch (format) {

            case 1:
                screeningFormat = "REGULAR";
                basePrice = 300.00;
                break;

            case 2:
                screeningFormat = "3D";
                basePrice = 400.00;
                break;

            case 3:
                screeningFormat = "IMAX";
                basePrice = 450.00;
                break;

            default:
                System.out.println("Invalid format selected.");
                sc.close();
                return;
        }

        // Peak hour is from 5:00 PM to 8:00 PM
        if (hour >= 17 && hour <= 20) {
            peakHourFee = 50.00;
        }

        // Calculate total cost
        double totalCost = basePrice + peakHourFee;

        // Ticket breakdown
        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("         TICKET BREAKDOWN");
        System.out.println("---------------------------------");

        System.out.printf("Screening Format: %s%n", screeningFormat);
        System.out.printf("Base Ticket Price: PHP %.2f%n", basePrice);
        System.out.printf("Peak Hour Fee:     PHP %.2f%n", peakHourFee);

        System.out.println("---------------------------------");

        System.out.printf("TOTAL TICKET COST: PHP %.2f%n", totalCost);
        System.out.println("STATUS: SEAT RESERVED");

        System.out.println("---------------------------------");

        sc.close();
    }
}