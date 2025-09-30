package structural.composite;

/** Leaf */
public class DeviceLeaf implements DeviceComponent {
    private final String name;

    public DeviceLeaf(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        System.out.println(name + " is ON");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " is OFF");
    }
}
