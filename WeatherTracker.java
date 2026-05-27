import java.util.ArrayList;
import java.util.Scanner;

public class WeatherTracker {

    public static void main(String[] args) {

        // Two ArrayLists: one for days, one for temperatures
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        String[] weekdays = {"Monday","Tuesday","Wednesday",
                             "Thursday","Friday","Saturday","Sunday"};

        // Loop through each day and collect input
        for (String day : weekdays) {
            System.out.print("Enter average temperature for " + day + ": ");
            double temp = scanner.nextDouble();
            days.add(day);
            temps.add(temp);
        }

        // Ask for a day or "week"
        System.out.print("\nEnter a day (e.g. Monday) or 'week' for all: ");
        String input = scanner.next();

        if (input.equalsIgnoreCase("week")) {
            // Show all days and compute the average
            double total = 0;
            System.out.println("\nWeekly temperatures:");
            for (int i = 0; i < days.size(); i++) {
                System.out.println("  " + days.get(i) + ": " + temps.get(i) + "°F");
                total += temps.get(i);
            }
            double avg = total / temps.size();
            System.out.printf("\nWeekly average: %.1f°F%n", avg);

        } else {
            // Find and display just that day
            boolean found = false;
            for (int i = 0; i < days.size(); i++) {
                if (days.get(i).equalsIgnoreCase(input)) {
                    System.out.println(days.get(i) + ": " + temps.get(i) + "°F");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Day not found. Please enter a valid day name.");
            }
        }

        scanner.close();
    }
}