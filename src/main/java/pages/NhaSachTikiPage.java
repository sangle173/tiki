package pages;

import com.codeborne.selenide.SelenideElement;
import constants.AppConstants;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Nha Sach Tiki page object
 */
public class NhaSachTikiPage extends BasePage {

    // Locators
    private final SelenideElement breadcrumb = $(".breadcrumb");
    private final SelenideElement pageTitle = $("h1");
    private final SelenideElement allButton = $x("//button[contains(@class,'grYDwO')]//div[text()='Tất cả']/parent::button");

    @Step("Verify breadcrumb text")
    public boolean verifyBreadcrumb() {
        logger.info("Verifying breadcrumb text: {}", AppConstants.EXPECTED_BREADCRUMB);
        shouldBeVisible(breadcrumb, "Breadcrumb");
        String actualBreadcrumb = getText(breadcrumb, "Breadcrumb").trim();
        boolean isCorrect = actualBreadcrumb.contains(AppConstants.HOME_BREADCRUMB) &&
                           actualBreadcrumb.contains(AppConstants.NHASACH_BREADCRUMB);
        logger.info("Breadcrumb verification result: {} (Expected: {}, Actual: {})",
                   isCorrect, AppConstants.EXPECTED_BREADCRUMB, actualBreadcrumb);
        return isCorrect;
    }

    @Step("Click on 'Tất cả' button under 'Tất cả sản phẩm' section")
    public FilterDialogPage clickAllProductsButton() {
        logger.info("Clicking on 'Tất cả' button");
        
        
        scrollToElement(allButton, "'Tất cả' button");
        clickElement(allButton, "'Tất cả' button");
        
        return new FilterDialogPage();
    }

    @Step("Verify Nha Sach Tiki page is loaded")
    public boolean isPageLoaded() {
        logger.info("Verifying Nha Sach Tiki page is loaded");
        return isElementDisplayed(pageTitle, "Page title") &&
               isElementDisplayed(breadcrumb, "Breadcrumb");
    }
}
