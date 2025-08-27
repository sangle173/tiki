package pages;

import com.codeborne.selenide.SelenideElement;
import enums.WaitStrategy;
import io.qameta.allure.Step;
import org.openqa.selenium.ElementClickInterceptedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PopupHandler;
import utils.WaitUtils;

import static com.codeborne.selenide.Selenide.*;

/**
 * Base page class containing common functionality for all page objects
 */
public abstract class BasePage {
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);

    @Step("Wait for element to be visible: {elementDescription}")
    protected void shouldBeVisible(SelenideElement element, String elementDescription) {
        logger.info("Waiting for element to be visible: {}", elementDescription);
        WaitUtils.waitForElement(element, WaitStrategy.VISIBLE);
    }

    @Step("Wait for element to be clickable: {elementDescription}")
    protected void shouldBeClickable(SelenideElement element, String elementDescription) {
        logger.info("Waiting for element to be clickable: {}", elementDescription);
        WaitUtils.waitForElement(element, WaitStrategy.CLICKABLE);
    }

    @Step("Click on element: {elementDescription}")
    protected void clickElement(SelenideElement element, String elementDescription) {
        logger.info("Clicking on element: {}", elementDescription);
        
        try {
            shouldBeClickable(element, elementDescription);
            element.click();
            logger.info("Successfully clicked on: {}", elementDescription);
        } catch (ElementClickInterceptedException e) {
            logger.warn("Click intercepted, attempting to handle blocking elements: {}", e.getMessage());
            
            // Try to close any popups that might be blocking
            PopupHandler.closePopupIfVisible();
            sleep(1000);
            
            // Try clicking again
            try {
                shouldBeClickable(element, elementDescription);
                element.click();
                logger.info("Successfully clicked on: {} after handling interception", elementDescription);
            } catch (ElementClickInterceptedException e2) {
                logger.warn("Click still intercepted, trying JavaScript click: {}", e2.getMessage());
                // Use JavaScript click as last resort
                executeJavaScript("arguments[0].click();", element);
                logger.info("Successfully clicked on: {} using JavaScript", elementDescription);
            }
        }
    }

    @Step("Enter text '{text}' into: {elementDescription}")
    protected void enterText(SelenideElement element, String text, String elementDescription) {
        logger.info("Entering text '{}' into: {}", text, elementDescription);
        shouldBeVisible(element, elementDescription);
        element.clear();
        element.setValue(text);
        logger.info("Successfully entered text into: {}", elementDescription);
    }

    @Step("Get text from element: {elementDescription}")
    protected String getText(SelenideElement element, String elementDescription) {
        logger.info("Getting text from element: {}", elementDescription);
        shouldBeVisible(element, elementDescription);
        String text = element.getText();
        logger.info("Retrieved text '{}' from: {}", text, elementDescription);
        return text;
    }

    @Step("Check if element is displayed: {elementDescription}")
    protected boolean isElementDisplayed(SelenideElement element, String elementDescription) {
        logger.info("Checking if element is displayed: {}", elementDescription);
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: {}", elementDescription);
            return false;
        }
    }

    @Step("Scroll to element: {elementDescription}")
    protected void scrollToElement(SelenideElement element, String elementDescription) {
        logger.info("Scrolling to element: {}", elementDescription);
        element.scrollTo();
        logger.info("Successfully scrolled to: {}", elementDescription);
    }

    @Step("Wait for page to load")
    protected void waitForPageLoad() {
        logger.info("Waiting for page to load");
        sleep(1000); // Minimal wait for page stability
    }
}
