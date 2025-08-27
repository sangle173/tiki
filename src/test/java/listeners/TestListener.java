package listeners;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import driver.DriverFactory;
import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ConfigManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Test listener for handling test events, screenshots, and video recording
 */
public class TestListener implements ITestListener {
    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);
    private final ConfigManager config = ConfigManager.getInstance();

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Starting test: {}", result.getMethod().getMethodName());
        DriverFactory.initializeDriver();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test passed: {}", result.getMethod().getMethodName());
        attachScreenshot("Final Screenshot");
        DriverFactory.quitDriver();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: {}", result.getMethod().getMethodName());
        logger.error("Failure reason: {}", result.getThrowable().getMessage());

        // Attach screenshot on failure
        attachScreenshot("Failure Screenshot");

        // Attach page source on failure
        attachPageSource();

        // Attach video if enabled
        if (config.isVideoRecordingEnabled()) {
            attachVideo();
        }

        DriverFactory.quitDriver();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test skipped: {}", result.getMethod().getMethodName());
        DriverFactory.quitDriver();
    }

    @Attachment(value = "{attachmentName}", type = "image/png")
    public byte[] attachScreenshot(String attachmentName) {
        try {
            if (WebDriverRunner.hasWebDriverStarted()) {
                return ((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BYTES);
            }
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
        }
        return new byte[0];
    }

    @Attachment(value = "Page Source", type = "text/html")
    public String attachPageSource() {
        try {
            if (WebDriverRunner.hasWebDriverStarted()) {
                return WebDriverRunner.getWebDriver().getPageSource();
            }
        } catch (Exception e) {
            logger.error("Failed to capture page source: {}", e.getMessage());
        }
        return "Page source not available";
    }

    @Attachment(value = "Video", type = "video/mp4")
    public byte[] attachVideo() {
        try {
            // Video attachment logic would go here
            // This is a placeholder for video recording integration
            logger.info("Video recording attachment placeholder");
        } catch (Exception e) {
            logger.error("Failed to attach video: {}", e.getMessage());
        }
        return new byte[0];
    }
}
