package driver;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.ConfigManager;

/**
 * Driver factory for browser initialization and management
 */
public class DriverFactory {
    private static final Logger logger = LoggerFactory.getLogger(DriverFactory.class);
    private static final ConfigManager config = ConfigManager.getInstance();

    public static void initializeDriver() {
        BrowserType browserType = config.getBrowser();
        logger.info("Initializing {} browser", browserType.getBrowserName());

        setupSelenideConfiguration();
        setupBrowser(browserType);

        logger.info("Browser initialized successfully");
    }

    private static void setupSelenideConfiguration() {
        Configuration.timeout = config.getBrowserTimeout();
        Configuration.pageLoadTimeout = config.getPageLoadTimeout();
        Configuration.baseUrl = config.getBaseUrl();
        Configuration.headless = config.isHeadless();
        Configuration.screenshots = true;
        Configuration.savePageSource = true;
        Configuration.reportsFolder = config.getScreenshotPath();
        Configuration.browserSize = "1920x1080";
        Configuration.fastSetValue = true;
        Configuration.clickViaJs = false;
    }

    private static void setupBrowser(BrowserType browserType) {
        WebDriver driver;

        switch (browserType) {
            case CHROME:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions());
                break;
            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(getFirefoxOptions());
                break;
            case EDGE:
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver(getEdgeOptions());
                break;
            default:
                throw new IllegalArgumentException("Browser type not supported: " + browserType);
        }

        WebDriverRunner.setWebDriver(driver);
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");

        if (config.isHeadless()) {
            options.addArguments("--headless");
        }

        return options;
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        if (config.isHeadless()) {
            options.addArguments("--headless");
        }

        return options;
    }

    private static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        if (config.isHeadless()) {
            options.addArguments("--headless");
        }

        return options;
    }

    public static void quitDriver() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            logger.info("Closing browser");
            Selenide.closeWebDriver();
        }
    }
}
