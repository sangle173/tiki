package pages;

import com.codeborne.selenide.SelenideElement;
import constants.AppConstants;
import io.qameta.allure.Step;
import utils.PopupHandler;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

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
        
        // Aggressive popup handling for Tiki
        PopupHandler.closeTikiPopupAggressively();
        waitForPageLoad();
        
        shouldBeVisible(homePageLogo, "Tiki logo");
        logger.info("Successfully navigated to Tiki homepage");
        return this;
    }

    @Step("Click on 'Nhà Sách Tiki' menu")
    public NhaSachTikiPage clickNhaSachTikiMenu() {
        logger.info("Clicking on 'Nhà Sách Tiki' menu");
        
        // Ensure no popup is blocking the element before clicking
        PopupHandler.closeTikiPopupAggressively();
        waitForPageLoad();
        
        try {
            clickElement(nhaSachTikiMenu, "Nhà Sách Tiki menu");
        } catch (Exception e) {
            logger.warn("Normal click failed, trying JavaScript click: {}", e.getMessage());
            // Fallback: Use JavaScript click directly
            executeJavaScript("arguments[0].click();", nhaSachTikiMenu);
            logger.info("Successfully clicked 'Nhà Sách Tiki' menu using JavaScript");
        }
        
        return new NhaSachTikiPage();
    }

    @Step("Verify home page is loaded")
    public boolean isHomePageLoaded() {
        logger.info("Verifying home page is loaded");
        return isElementDisplayed(homePageLogo, "Tiki logo");
    }
}
