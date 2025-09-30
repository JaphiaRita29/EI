package structural.composite;

import java.util.ArrayList;
import java.util.List;

/** Composite */
public class DeviceGroup implements DeviceComponent {
    private final String groupName;
    private final List<DeviceComponent> children = new ArrayList<>();

    public DeviceGroup(String groupName) {
        this.groupName = groupName;
    }

    public void add(DeviceComponent component) {
        children.add(component);
    }

    public void remove(DeviceComponent component) {
        children.remove(component);
    }

    @Override
    public void turnOn() {
        System.out.println(groupName + " group turning ON...");
        children.forEach(DeviceComponent::turnOn);
    }

    @Override
    public void turnOff() {
        System.out.println(groupName + " group turning OFF...");
        children.forEach(DeviceComponent::turnOff);
    }
}
