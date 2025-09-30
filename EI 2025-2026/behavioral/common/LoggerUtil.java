package behavioral.common;

import java.time.LocalDateTime;

public class LoggerUtil {
    public static void info(String message) {
        System.out.println(LocalDateTime.now() + " [INFO] " + message);
    }

    public static void warn(String message) {
        System.out.println(LocalDateTime.now() + " [WARN] " + message);
    }

    public static void error(String message, Exception e) {
        System.err.println(LocalDateTime.now() + " [ERROR] " + message + " | " + e.getMessage());
    }
}
