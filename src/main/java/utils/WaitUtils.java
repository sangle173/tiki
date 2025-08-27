package utils;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import enums.WaitStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

/**
 * Wait utilities for different wait strategies without using hard sleep
 */
public class WaitUtils {
    private static final Logger logger = LoggerFactory.getLogger(WaitUtils.class);
    private static final int DEFAULT_TIMEOUT = 10;
    private static final int LONG_TIMEOUT = 30;
    private static final int SHORT_TIMEOUT = 5;

    public static void waitForElement(SelenideElement element, WaitStrategy strategy) {
        waitForElement(element, strategy, DEFAULT_TIMEOUT);
    }

    public static void waitForElement(SelenideElement element, WaitStrategy strategy, int timeoutInSeconds) {
        logger.info("Waiting for element with strategy: {} for {} seconds", strategy.getStrategy(), timeoutInSeconds);

        try {
            switch (strategy) {
                case CLICKABLE:
                    element.shouldBe(Condition.enabled, Duration.ofSeconds(timeoutInSeconds));
                    break;
                case VISIBLE:
                    element.shouldBe(Condition.visible, Duration.ofSeconds(timeoutInSeconds));
                    break;
                case PRESENT:
                    element.should(Condition.exist, Duration.ofSeconds(timeoutInSeconds));
                    break;
                case INVISIBLE:
                    element.shouldBe(Condition.hidden, Duration.ofSeconds(timeoutInSeconds));
                    break;
                default:
                    element.shouldBe(Condition.visible, Duration.ofSeconds(timeoutInSeconds));
            }
            logger.info("Element wait completed successfully");
        } catch (Exception e) {
            logger.error("Wait for element failed: {}", e.getMessage());
            throw e;
        }
    }

    public static void waitForTextToBePresent(SelenideElement element, String text) {
        waitForTextToBePresent(element, text, DEFAULT_TIMEOUT);
    }

    public static void waitForTextToBePresent(SelenideElement element, String text, int timeoutInSeconds) {
        logger.info("Waiting for text '{}' to be present in element for {} seconds", text, timeoutInSeconds);
        element.shouldHave(Condition.text(text), Duration.ofSeconds(timeoutInSeconds));
    }

    public static void waitForAttributeToContain(SelenideElement element, String attribute, String value) {
        waitForAttributeToContain(element, attribute, value, DEFAULT_TIMEOUT);
    }

    public static void waitForAttributeToContain(SelenideElement element, String attribute, String value, int timeoutInSeconds) {
        logger.info("Waiting for attribute '{}' to contain '{}' for {} seconds", attribute, value, timeoutInSeconds);
        element.shouldHave(Condition.attribute(attribute, value), Duration.ofSeconds(timeoutInSeconds));
    }

    public static int getShortTimeout() {
        return SHORT_TIMEOUT;
    }

    public static int getDefaultTimeout() {
        return DEFAULT_TIMEOUT;
    }

    public static int getLongTimeout() {
        return LONG_TIMEOUT;
    }
}
