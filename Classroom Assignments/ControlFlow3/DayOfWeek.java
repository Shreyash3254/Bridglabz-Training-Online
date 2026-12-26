package ControlFlow3;
public class DayOfWeek {
    public static void main(String[] args) {

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        if (month < 1 || month > 12 || year < 1582) {
            System.out.println("Invalid date");
            return;
        }

        int y0 = year - (14 - month) / 12;

        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        int m0 = month + 12 * ((14 - month) / 12) - 2;

        int dayOfWeek = (day + x + (31 * m0) / 12) % 7;

        if (day < 1 || day > 31) {
            System.out.println("Invalid date");
            return;
        }

        String[] days = {
                "Sunday",
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday"
        };

        System.out.println("Day of the week: " + days[dayOfWeek]);
    }
}