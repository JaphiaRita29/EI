package creational.builder;

import java.util.Objects;

/** Builder class */
public class SmartDeviceBuilder {
    private String name;
    private String type;
    private int batteryLevel = 100; // default

    public SmartDeviceBuilder setName(String name) {
        this.name = Objects.requireNonNull(name, "Device name cannot be null");
        return this;
    }

    public SmartDeviceBuilder setType(String type) {
        this.type = Objects.requireNonNull(type, "Device type cannot be null");
        return this;
    }

    public SmartDeviceBuilder setBatteryLevel(int batteryLevel) {
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Battery level must be between 0 and 100");
        }
        this.batteryLevel = batteryLevel;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public SmartDevice build() {
        if (name == null || type == null) {
            throw new IllegalStateException("Device must have a name and type");
        }
        return new SmartDevice(this);
    }
}
