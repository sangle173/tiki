package utils;

import enums.BrowserType;
import enums.Environment;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration manager to handle properties file and environment variables
 */
public class ConfigManager {
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";
    private static Properties properties;
    private static ConfigManager instance;

    private ConfigManager() {
        loadProperties();
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    private void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + CONFIG_FILE_PATH, e);
        }
    }

    public String getProperty(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }

    public String getProperty(String key, String defaultValue) {
        return System.getProperty(key, properties.getProperty(key, defaultValue));
    }

    public BrowserType getBrowser() {
        String browser = getProperty("browser", "chrome");
        return BrowserType.fromString(browser);
    }

    public Environment getEnvironment() {
        String env = getProperty("environment", "prod");
        return Environment.fromString(env);
    }

    public String getBaseUrl() {
        return getEnvironment().getBaseUrl();
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("browser.headless", "false"));
    }

    public int getBrowserTimeout() {
        return Integer.parseInt(getProperty("browser.timeout", "10000"));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("browser.page.load.timeout", "30000"));
    }

    public boolean isVideoRecordingEnabled() {
        return Boolean.parseBoolean(getProperty("video.recording.enabled", "false"));
    }

    public String getVideoPath() {
        return getProperty("video.recording.path", "target/videos");
    }

    public String getScreenshotPath() {
        return getProperty("screenshot.path", "target/screenshots");
    }

    public int getRetryCount() {
        return Integer.parseInt(getProperty("retry.count", "2"));
    }
}
