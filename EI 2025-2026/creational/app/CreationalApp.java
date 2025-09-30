package creational.app;

import java.util.Scanner;

import creational.builder.SmartDevice;
import creational.builder.SmartDeviceBuilder;
import creational.singleton.ConfigurationManager;

/**
 * Demonstrates Singleton & Builder patterns with user input
 */
public class CreationalApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Creational Patterns Demo");
        System.out.println("1 - Show ConfigurationManager (Singleton)");
        System.out.println("2 - Build a SmartDevice (Builder)");
        System.out.println("exit - Quit");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                break;
            }

            switch (line) {
                case "1":
                    System.out.println(ConfigurationManager.getInstance());
                    break;

                case "2":
                    System.out.print("Enter device name: ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Enter device type: ");
                    String type = scanner.nextLine().trim();

                    try {
                        SmartDevice device = new SmartDeviceBuilder()
                                .setName(name)
                                .setType(type)
                                .build();
                        System.out.println("Created: " + device);
                    } catch (Exception e) {
                        System.out.println("Error creating device: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Unknown command");
            }
        }

        scanner.close();
    }
}
