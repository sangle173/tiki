package utils;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class PopupHandler {
    private static final Logger logger = LoggerFactory.getLogger(PopupHandler.class);

    // Common popup close button selectors
    private static final String[] CLOSE_BUTTON_SELECTORS = {
            "//img[@alt='close-icon']",
            "//div[@data-view-id='popup-manager.close']",
            "//div[@class='sc-cbd12f50-3 hgCnrk']",
            "//div[@class='sc-cbd12f50-2 gLMejz']//img[@alt='close-icon']",
            "//button[contains(@class,'close')]",
            "//div[contains(@class,'close')]",
            "//span[contains(@class,'close')]",
            "//i[contains(@class,'close')]",
            "//div[@role='dialog']//button",
            "//div[contains(@class,'modal')]//button[contains(@class,'close')]",
            "//div[contains(@class,'popup')]//button[contains(@class,'close')]",
            "//button[@aria-label='Close']",
            "//button[@title='Close']",
            "//div[@class='modal-close']",
            "//div[@class='popup-close']"
    };

    // Common popup container selectors
    private static final String[] POPUP_CONTAINER_SELECTORS = {
            "//div[@class='sc-cbd12f50-2 gLMejz']",
            "//div[@data-view-id='popup-manager']",
            "//div[contains(@class,'modal')]",
            "//div[contains(@class,'popup')]",
            "//div[@role='dialog']",
            "//div[contains(@class,'overlay')]",
            "//div[contains(@class,'backdrop')]"
    };

    @Step("Close any visible popups")
    public static void closeAnyVisiblePopup() {
        logger.info("Checking for visible popups");

        try {
            // Quick check if any popup containers are visible first
            boolean popupFound = false;
            String foundPopupSelector = null;

            for (String selector : POPUP_CONTAINER_SELECTORS) {
                SelenideElement popup = $x(selector);
                if (popup.exists() && popup.isDisplayed()) {
                    logger.info("Found visible popup with selector: {}", selector);
                    popupFound = true;
                    foundPopupSelector = selector;
                    break;
                }
            }

            if (!popupFound) {
                logger.debug("No popups found - skipping close actions");
                return;
            }

            logger.info("Attempting to close popup: {}", foundPopupSelector);

            // Try to close the popup using various close button selectors
            boolean popupClosed = false;
            for (String selector : CLOSE_BUTTON_SELECTORS) {
                SelenideElement closeButton = $x(selector);
                if (closeButton.exists() && closeButton.isDisplayed()) {
                    logger.info("Clicking close button with selector: {}", selector);
                    closeButton.click();

                    // Wait a bit to see if popup is closed
                    sleep(1000);

                    // Check if popup is still visible
                    SelenideElement originalPopup = $x(foundPopupSelector);
                    if (!originalPopup.exists() || !originalPopup.isDisplayed()) {
                        logger.info("Popup successfully closed");
                        popupClosed = true;
                        break;
                    }
                }
            }

            if (!popupClosed) {
                // If close button didn't work, try pressing ESC key
                logger.info("Close button didn't work, trying ESC key");
                actions().sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                sleep(1000);

                // Check if popup is closed after ESC
                SelenideElement originalPopup = $x(foundPopupSelector);
                if (!originalPopup.exists() || !originalPopup.isDisplayed()) {
                    logger.info("Popup closed with ESC key");
                    popupClosed = true;
                }
            }

            if (!popupClosed) {
                // If ESC didn't work, try clicking outside the popup
                logger.info("ESC key didn't work, trying to click outside popup");
                $("body").click();
                sleep(1000);

                // Final check
                SelenideElement originalPopup = $x(foundPopupSelector);
                if (!originalPopup.exists() || !originalPopup.isDisplayed()) {
                    logger.info("Popup closed by clicking outside");
                } else {
                    logger.warn("Unable to close popup with selector: {}", foundPopupSelector);
                }
            }

        } catch (Exception e) {
            logger.warn("Error while trying to close popup: {}", e.getMessage());
        }
    }

    @Step("Close Tiki popup aggressively")
    public static void closeTikiPopupAggressively() {
        logger.info("Aggressively closing Tiki popup");

        try {
            // Based on the HTML structure, the close button is an img with alt="close-icon"
            // Let's try multiple approaches to find and click it
            String[] tikiCloseButtonSelectors = {
                    "//img[@alt='close-icon']",
                    "//img[@alt='close-icon' and contains(@class,'hFEtiz')]",
                    "//img[@alt='close-icon' and @width='32']",
                    "//picture//img[@alt='close-icon']",
                    "//div[contains(@style,'flex-direction: column')]//img[@alt='close-icon']",
                    "//div[@data-view-id='popup-manager.close']",
                    "//div[@class='sc-cbd12f50-3 hgCnrk']"
            };

            boolean popupClosed = false;
            
            // First, let's try to find the specific close icon image
            for (String selector : tikiCloseButtonSelectors) {
                try {
                    SelenideElement closeButton = $x(selector);
                    if (closeButton.exists() && closeButton.isDisplayed()) {
                        logger.info("Found Tiki popup close button with selector: {}", selector);
                        
                        // Try JavaScript click first since it's more reliable for overlapping elements
                        try {
                            logger.info("Trying JavaScript click on close button");
                            executeJavaScript("arguments[0].click();", closeButton);
                            sleep(1500);
                            
                            // Check if popup is gone by looking for the close button
                            if (!closeButton.exists() || !closeButton.isDisplayed()) {
                                logger.info("Popup closed successfully with JavaScript click");
                                popupClosed = true;
                                break;
                            }
                        } catch (Exception e) {
                            logger.warn("JavaScript click failed, trying regular click: {}", e.getMessage());
                            // Try regular click as fallback
                            try {
                                closeButton.click();
                                sleep(1500);
                                
                                // Check if popup is gone
                                if (!closeButton.exists() || !closeButton.isDisplayed()) {
                                    logger.info("Popup closed successfully with regular click");
                                    popupClosed = true;
                                    break;
                                }
                            } catch (Exception e2) {
                                logger.warn("Regular click also failed: {}", e2.getMessage());
                            }
                        }
                    }
                } catch (Exception e) {
                    logger.debug("Selector {} not found or not clickable: {}", selector, e.getMessage());
                }
            }

            if (!popupClosed) {
                // Try to click anywhere in the close area using coordinates
                logger.info("Direct selectors didn't work, trying coordinate-based click");
                try {
                    // Find any popup container and try to click in the upper right corner
                    SelenideElement popupContainer = null;
                    String[] containerSelectors = {
                            "//div[@class='sc-cbd12f50-2 gLMejz']",
                            "//div[@data-view-id='popup-manager']",
                            "//div[contains(@class,'modal')]",
                            "//div[contains(@style,'flex-direction: column')]"
                    };
                    
                    for (String containerSelector : containerSelectors) {
                        SelenideElement container = $x(containerSelector);
                        if (container.exists() && container.isDisplayed()) {
                            popupContainer = container;
                            logger.info("Found popup container with selector: {}", containerSelector);
                            break;
                        }
                    }
                    
                    if (popupContainer != null) {
                        // Try to use JavaScript to find and click the close button within the container
                        String jsScript = 
                            "var container = arguments[0];" +
                            "var closeImg = container.querySelector('img[alt=\"close-icon\"]');" +
                            "if (closeImg) {" +
                            "  closeImg.click();" +
                            "  return true;" +
                            "}" +
                            "return false;";
                        
                        Boolean result = executeJavaScript(jsScript, popupContainer);
                        if (Boolean.TRUE.equals(result)) {
                            logger.info("Successfully clicked close button using JavaScript within container");
                            sleep(1500);
                            popupClosed = true;
                        }
                    }
                } catch (Exception e) {
                    logger.warn("Coordinate-based click failed: {}", e.getMessage());
                }
            }

            if (!popupClosed) {
                // Try pressing ESC key multiple times
                logger.info("Standard approaches didn't work, trying ESC key");
                for (int i = 0; i < 3; i++) {
                    actions().sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                    sleep(500);
                }
                sleep(1000);
                
                // Check if ESC worked
                SelenideElement testPopup = $x("//img[@alt='close-icon']");
                if (!testPopup.exists() || !testPopup.isDisplayed()) {
                    logger.info("Popup closed successfully with ESC key");
                    popupClosed = true;
                }
            }

            if (!popupClosed) {
                // Last resort: try clicking outside the popup
                logger.info("ESC didn't work, trying to click outside popup");
                try {
                    // Click on body element or header area
                    $("body").click();
                    sleep(1000);
                    
                    // Try clicking on header/navigation area if it exists
                    SelenideElement header = $x("//header");
                    if (header.exists()) {
                        header.click();
                        sleep(1000);
                    }
                    
                    // Final check
                    SelenideElement testPopup = $x("//img[@alt='close-icon']");
                    if (!testPopup.exists() || !testPopup.isDisplayed()) {
                        logger.info("Popup closed by clicking outside");
                    } else {
                        logger.warn("Unable to close popup - all methods failed");
                    }
                } catch (Exception e) {
                    logger.warn("Click outside popup failed: {}", e.getMessage());
                }
            }

        } catch (Exception e) {
            logger.warn("Error in aggressive popup closing: {}", e.getMessage());
        }
    }

    @Step("Check if any popup is visible")
    public static boolean isPopupVisible() {
        try {
            for (String selector : POPUP_CONTAINER_SELECTORS) {
                SelenideElement popup = $x(selector);
                if (popup.exists() && popup.isDisplayed()) {
                    logger.debug("Popup found with selector: {}", selector);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            logger.warn("Error while checking for popups: {}", e.getMessage());
            return false;
        }
    }

    @Step("Close popup only if visible")
    public static void closePopupIfVisible() {
        if (isPopupVisible()) {
            logger.info("Popup detected, attempting to close");
            closeAnyVisiblePopup();
        } else {
            logger.debug("No popup visible, skipping close action");
        }
    }

    @Step("Wait for page to be interactive (no blocking popups)")
    public static void waitForPageInteractive() {
        logger.info("Waiting for page to become interactive");

        int attempts = 0;
        int maxAttempts = 3; // Reduced from 5 to 3 for efficiency

        while (attempts < maxAttempts) {
            // Only check for popups, don't auto-close them here
            boolean hasBlockingPopup = false;
            for (String selector : POPUP_CONTAINER_SELECTORS) {
                SelenideElement popup = $x(selector);
                if (popup.exists() && popup.isDisplayed()) {
                    logger.info("Found blocking popup, attempting to close it");
                    closeAnyVisiblePopup();
                    hasBlockingPopup = true;
                    break;
                }
            }

            if (!hasBlockingPopup) {
                // Check if page is interactive by trying to find main navigation
                if ($x("//nav").exists() || $x("//header").exists() || $x("//div[@role='navigation']").exists()) {
                    logger.info("Page appears to be interactive");
                    return;
                }
            }

            attempts++;
            sleep(1000); // Reduced sleep time
        }

        logger.warn("Page may not be fully interactive after {} attempts", maxAttempts);
    }
}
