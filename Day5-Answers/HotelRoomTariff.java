import java.util.Scanner;

public class HotelRoomTariff {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char roomType = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        boolean isPeakSeason = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Weekend (Yes/No): ");
        boolean isWeekend = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Breakfast (Yes/No): ");
        boolean hasBreakfast = sc.next().equalsIgnoreCase("Yes");

        double baseRate;
        switch (roomType) {
            case 'S':
                baseRate = 2500.0;
                break;
            case 'D':
                baseRate = 4000.0;
                break;
            case 'U':
                baseRate = 7000.0;
                break;
            default:
                System.out.println("Invalid room type.");
                sc.close();
                return;
        }

        double nightlyRate = baseRate;
        if (isPeakSeason) {
            nightlyRate += baseRate * 0.25;
        }

        if (isWeekend) {
            nightlyRate += 500.0;
        }
        if (hasBreakfast) {
            nightlyRate += 350.0;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}