package structural.app;

import java.util.Scanner;

import structural.adapter.Voltage110V;
import structural.adapter.Voltage220V;
import structural.adapter.VoltageAdapter;
import structural.composite.DeviceGroup;
import structural.composite.DeviceLeaf;

/**
 * Structural patterns demo: Adapter + Composite
 */
public class StructuralApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Structural Patterns Demo");
        System.out.println("1 - Use VoltageAdapter");
        System.out.println("2 - Use DeviceGroup (Composite)");
        System.out.println("exit - Quit");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit"))
                break;

            switch (line) {
                case "1":
                    Voltage220V v220 = new Voltage220V();
                    Voltage110V adapter = new VoltageAdapter(v220);
                    adapter.supply110V();
                    break;
                case "2":
                    DeviceLeaf light1 = new DeviceLeaf("Light1");
                    DeviceLeaf light2 = new DeviceLeaf("Light2");
                    DeviceGroup group = new DeviceGroup("LivingRoom");
                    group.add(light1);
                    group.add(light2);
                    group.turnOn();
                    group.turnOff();
                    break;
                default:
                    System.out.println("Unknown command");
            }
        }

        scanner.close();
    }
}
