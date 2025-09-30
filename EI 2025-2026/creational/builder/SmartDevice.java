package creational.builder;

/** Product class */
public class SmartDevice {
    private final String name;
    private final String type;
    private final int batteryLevel;

    // Private constructor so objects can only be created via builder
    SmartDevice(SmartDeviceBuilder builder) {
        this.name = builder.getName();
        this.type = builder.getType();
        this.batteryLevel = builder.getBatteryLevel();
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

    @Override
    public String toString() {
        return "SmartDevice{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", batteryLevel=" + batteryLevel +
                '}';
    }
}
