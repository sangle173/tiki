package pages;

import com.codeborne.selenide.SelenideElement;
import constants.AppConstants;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Filter dialog page object for handling all filters functionality
 */
public class FilterDialogPage extends BasePage {

    // Locators
    private final SelenideElement filterDialogTitle = $x("//h3[contains(text(),'" + AppConstants.ALL_FILTERS_DIALOG_TITLE + "')]");
    private final SelenideElement fahasaCheckbox = $x("//span[contains(text(),'" + AppConstants.SUPPLIER_FAHASA + "')]//parent::label//input[@type='checkbox']");
    private final SelenideElement fahasaLabel = $x("//span[contains(text(),'" + AppConstants.SUPPLIER_FAHASA + "')]");
    private final SelenideElement minPriceInput = $("input[placeholder*='Từ']");
    private final SelenideElement maxPriceInput = $("input[placeholder*='Đến']");
    private final SelenideElement viewResultsButton = $x("//button[contains(text(),'" + AppConstants.VIEW_RESULTS_BUTTON + "')]");
    private final SelenideElement priceRangeSection = $(".price-range");

    @Step("Verify 'Tất cả bộ lọc' dialog is displayed")
    public boolean isFilterDialogDisplayed() {
        logger.info("Verifying filter dialog is displayed");
        shouldBeVisible(filterDialogTitle, "Filter dialog title");
        return isElementDisplayed(filterDialogTitle, "Filter dialog title");
    }

    @Step("Check 'Nhà sách Fahasa' checkbox")
    public FilterDialogPage checkFahasaSupplier() {
        logger.info("Checking Fahasa supplier checkbox");
        shouldBeVisible(fahasaLabel, "Fahasa supplier label");
        scrollToElement(fahasaLabel, "Fahasa supplier");
        clickElement(fahasaLabel, "Fahasa supplier checkbox");
        logger.info("Successfully checked Fahasa supplier");
        return this;
    }

    @Step("Enter price range: {minPrice} - {maxPrice}")
    public FilterDialogPage enterPriceRange(String minPrice, String maxPrice) {
        logger.info("Entering price range: {} - {}", minPrice, maxPrice);

        // Scroll to price range section
        scrollToElement(priceRangeSection, "Price range section");

        // Enter minimum price
        shouldBeVisible(minPriceInput, "Minimum price input");
        enterText(minPriceInput, minPrice, "Minimum price input");

        // Enter maximum price
        shouldBeVisible(maxPriceInput, "Maximum price input");
        enterText(maxPriceInput, maxPrice, "Maximum price input");

        logger.info("Successfully entered price range: {} - {}", minPrice, maxPrice);
        return this;
    }

    @Step("Click 'Xem Kết quả' button")
    public ResultGridPage clickViewResultsButton() {
        logger.info("Clicking 'Xem Kết quả' button");
        shouldBeVisible(viewResultsButton, "View results button");
        clickElement(viewResultsButton, "View results button");
        return new ResultGridPage();
    }

    @Step("Apply filters with Fahasa supplier and price range")
    public ResultGridPage applyFilters() {
        logger.info("Applying filters: Fahasa supplier and price range {}-{}",
                   AppConstants.MIN_PRICE_STRING, AppConstants.MAX_PRICE_STRING);

        checkFahasaSupplier();
        enterPriceRange(AppConstants.MIN_PRICE_STRING, AppConstants.MAX_PRICE_STRING);
        return clickViewResultsButton();
    }
}
