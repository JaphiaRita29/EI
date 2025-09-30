package com.astronaut.scheduler.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Creates a configured java.util.logging.Logger with a file handler.
 * Includes a simple retry mechanism for transient IO errors.
 */
public class LoggerFactory {
    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = LOG_DIR + "/app.log";
    private static final int MAX_RETRIES = 3;
    private static final Logger LOGGER = Logger.getLogger("AstronautScheduler");

    public static Logger getLogger() {
        synchronized (LOGGER) {
            if (LOGGER.getHandlers().length == 0) {
                initLogger();
            }
            return LOGGER;
        }
    }

    private static void initLogger() {
        int attempts = 0;
        while (attempts < MAX_RETRIES) {
            try {
                if (!Files.exists(Paths.get(LOG_DIR))) {
                    Files.createDirectories(Paths.get(LOG_DIR));
                }
                FileHandler fh = new FileHandler(LOG_FILE, 1024 * 1024, 3, true);
                fh.setFormatter(new SimpleFormatter());
                LOGGER.addHandler(fh);
                LOGGER.setLevel(Level.INFO);
                LOGGER.info("Logger initialized.");
                return;
            } catch (IOException e) {
                attempts++;
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            }
        }
        // If we reach here we couldn't initialize file logging; log to console at least.
        LOGGER.setLevel(Level.INFO);
        LOGGER.warning("Failed to initialize file logging after retries. Using default handlers.");
    }
}
