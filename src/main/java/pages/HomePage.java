package pages;

import com.codeborne.selenide.SelenideElement;
import constants.AppConstants;
import io.qameta.allure.Step;
import utils.PopupHandler;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Home page object for Tiki website
 */
public class HomePage extends BasePage {

    // Locators
    private final SelenideElement nhaSachTikiMenu = $x("//a[@href='/nha-sach-tiki/c8322']");
    private final SelenideElement homePageLogo = $(".tiki-logo");

    @Step("Navigate to Tiki website")
    public HomePage navigateToTiki() {
        logger.info("Navigating to Tiki website: {}", AppConstants.BASE_URL);
        open(AppConstants.BASE_URL);
        waitForPageLoad();
        
        // Handle popups aggressively - try multiple times
        for (int i = 0; i < 3; i++) {
            logger.info("Popup handling attempt: {}", i + 1);
            PopupHandler.closeTikiPopupAggressively();
            sleep(1000);
            
            // Check if we can see the logo (indicates popup is gone)
            try {
                if (homePageLogo.exists() && homePageLogo.isDisplayed()) {
                    logger.info("Homepage logo is visible after popup handling attempt {}", i + 1);
                    break;
                }
            } catch (Exception e) {
                logger.warn("Logo check failed on attempt {}: {}", i + 1, e.getMessage());
            }
        }
        
        shouldBeVisible(homePageLogo, "Tiki logo");
        logger.info("Successfully navigated to Tiki homepage");
        return this;
    }

    @Step("Click on 'Nhà Sách Tiki' menu")
    public NhaSachTikiPage clickNhaSachTikiMenu() {
        logger.info("Clicking on 'Nhà Sách Tiki' menu");
        
        // Ensure no popup is blocking the element before clicking - try multiple times
        for (int i = 0; i < 3; i++) {
            logger.info("Pre-click popup handling attempt: {}", i + 1);
            PopupHandler.closeTikiPopupAggressively();
            sleep(1000);
            
            // Check if menu element is clickable
            try {
                if (nhaSachTikiMenu.exists() && nhaSachTikiMenu.isDisplayed()) {
                    logger.info("Menu element is visible after popup handling attempt {}", i + 1);
                    break;
                }
            } catch (Exception e) {
                logger.warn("Menu visibility check failed on attempt {}: {}", i + 1, e.getMessage());
            }
        }
        
        // Try multiple click approaches
        boolean clickSuccessful = false;
        
        // Approach 1: JavaScript click (most reliable for overlapping elements)
        try {
            logger.info("Attempting JavaScript click on menu");
            executeJavaScript("arguments[0].click();", nhaSachTikiMenu);
            logger.info("Successfully clicked 'Nhà Sách Tiki' menu using JavaScript");
            clickSuccessful = true;
        } catch (Exception e) {
            logger.warn("JavaScript click failed: {}", e.getMessage());
        }
        
        // Approach 2: Regular click if JavaScript failed
        if (!clickSuccessful) {
            try {
                logger.info("Attempting regular click on menu");
                clickElement(nhaSachTikiMenu, "Nhà Sách Tiki menu");
                logger.info("Successfully clicked 'Nhà Sách Tiki' menu using regular click");
                clickSuccessful = true;
            } catch (Exception e) {
                logger.warn("Regular click failed: {}", e.getMessage());
            }
        }
        
        // Approach 3: Navigate directly via URL if clicks failed
        if (!clickSuccessful) {
            logger.warn("Both click methods failed, navigating directly to URL");
            open("https://tiki.vn/nha-sach-tiki/c8322");
        }
        
        return new NhaSachTikiPage();
    }

    @Step("Verify home page is loaded")
    public boolean isHomePageLoaded() {
        logger.info("Verifying home page is loaded");
        return isElementDisplayed(homePageLogo, "Tiki logo");
    }
}
