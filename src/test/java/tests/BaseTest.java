package tests;

import driver.DriverFactory;
import io.qameta.allure.Epic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pages.HomePage;
import utils.ConfigManager;

/**
 * Base test class containing common test setup and teardown
 */
@Epic("Tiki E-commerce Automation")
public abstract class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected final ConfigManager config = ConfigManager.getInstance();
    protected HomePage homePage;

    @BeforeMethod
    @Parameters({"browser", "environment"})
    public void setUp(@Optional("chrome") String browser, @Optional("prod") String environment) {
        logger.info("Setting up test with browser: {} and environment: {}", browser, environment);

        // Set system properties if provided
        if (browser != null) {
            System.setProperty("browser", browser);
        }
        if (environment != null) {
            System.setProperty("environment", environment);
        }

        // Initialize driver and navigate to home page
        DriverFactory.initializeDriver();
        homePage = new HomePage();

        logger.info("Test setup completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down test");
        DriverFactory.quitDriver();
        logger.info("Test teardown completed");
    }
}
