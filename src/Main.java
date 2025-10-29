import java.util.*;
import java.util.regex.Pattern;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Cassa cassa = new Cassa();
        AirportImpl airport = new AirportImpl(cassa);

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add a tariff");
            System.out.println("2. Show the most expensive tariff");
            System.out.println("3. Show all tariffs");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = readIntInRange(0, 3);

            switch (choice) {
                case 1 -> addTarifMenu(airport, cassa);
                case 2 -> showMaxTarif(airport, cassa);
                case 3 -> showAllTarifs(cassa);
                case 0 -> {
                    System.out.println("Exiting the program...");
                    exit = true;
                }
            }
        }
    }


    private static void addTarifMenu(Airport airport, Cassa cassa) {
        System.out.println("\nAvailable destinations:");
        Destination[] destinations = Destination.values();
        for (int i = 0; i < destinations.length; i++) {
            System.out.printf("%d. %s%n", i + 1, destinations[i]);
        }

        int destinationIndex = readIntInRange(1, destinations.length);
        Destination destination = destinations[destinationIndex - 1];

        double price = readDoubleWithValidation("Enter the price (up to 10 digits): ");

        System.out.print("Is there a discount for this destination? (y/n): ");
        boolean hasDiscount = readYesNo();

        if (hasDiscount) {
            int discount = readIntInRange(0, 100);
            Tarif tarif = new Tarif(destination, price, discount);
            airport.addTarif(tarif);
        } else {
            Tarif tarif = new Tarif(destination, price);
            airport.addTarif(tarif);
        }

        System.out.println("✅ Tariff successfully added!");
    }


    private static void showMaxTarif(Airport airport, Cassa cassa) {
        List<Tarif> list = cassa.getTarifList();
        if (list.isEmpty()) {
            System.out.println("❗ No tariffs available.");
            return;
        }
        Tarif max = airport.getMaxDestination(list);
        System.out.printf("💰 The most expensive tariff: %s — %.2f RUB%n",
                max.getDestination(), max.getPrice());
    }


    private static void showAllTarifs(Cassa cassa) {
        List<Tarif> list = cassa.getTarifList();
        if (list.isEmpty()) {
            System.out.println("❗ No tariffs to display.");
            return;
        }

        System.out.println("\n📋 All tariffs:");
        for (Tarif t : list) {
            System.out.printf("%s — %.2f RUB%n", t.getDestination(), t.getPrice());
        }
    }



    private static int readIntInRange(int min, int max) {
        while (true) {
            System.out.print("Enter a number (" + min + "–" + max + "): ");
            String input = scanner.nextLine().trim();
            try {
                if (!input.matches("\\d{1,10}"))
                    throw new NumberFormatException("The number must contain up to 10 digits.");
                int value = Integer.parseInt(input);
                if (value < min || value > max)
                    throw new IllegalArgumentException("Enter a value between " + min + " and " + max + ".");
                return value;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static double readDoubleWithValidation(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                if (!Pattern.matches("\\d{1,10}(\\.\\d{1,2})?", input))
                    throw new NumberFormatException("Use up to 10 digits and max 2 after the decimal point.");
                double value = Double.parseDouble(input);
                if (value < 0)
                    throw new IllegalArgumentException("The value cannot be negative.");
                return value;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static boolean readYesNo() {
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y")) return true;
            if (input.equals("n")) return false;
            System.out.print("Please enter 'y' or 'n': ");
        }
    }
}
