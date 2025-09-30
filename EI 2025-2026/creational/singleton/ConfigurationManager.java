package creational.singleton;

import java.util.concurrent.atomic.AtomicReference;

/**
 * Singleton example: ConfigurationManager
 * Thread-safe lazy initialization with AtomicReference
 */
public final class ConfigurationManager {
    private static final AtomicReference<ConfigurationManager> INSTANCE = new AtomicReference<>();

    private final String environment;
    private final int maxDevices;

    private ConfigurationManager() {
        this.environment = "DEV";
        this.maxDevices = 10;
    }

    public static ConfigurationManager getInstance() {
        if (INSTANCE.get() == null) {
            INSTANCE.compareAndSet(null, new ConfigurationManager());
        }
        return INSTANCE.get();
    }

    public String getEnvironment() {
        return environment;
    }

    public int getMaxDevices() {
        return maxDevices;
    }

    @Override
    public String toString() {
        return "ConfigurationManager{" + "environment='" + environment + '\'' + ", maxDevices=" + maxDevices + '}';
    }
}
