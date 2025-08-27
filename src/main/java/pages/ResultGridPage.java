package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import constants.AppConstants;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

/**
 * Result grid page object for handling search results and verification
 */
public class ResultGridPage extends BasePage {

    // Locators
    private final SelenideElement highlightedFahasa = $x("//span[contains(@class,'selected') and contains(text(),'" + AppConstants.SUPPLIER_FAHASA + "')]");
    private final ElementsCollection productPrices = $$x("//div[contains(@class,'product-item')]//span[contains(@class,'price')]");
    private final SelenideElement resultsContainer = $(".product-list");
    private final SelenideElement filterAppliedTag = $x("//span[contains(text(),'" + AppConstants.HIGHLIGHTED_FAHASA_TEXT + "')]");

    @Step("Verify Fahasa supplier is highlighted")
    public boolean isFahasaHighlighted() {
        logger.info("Verifying Fahasa supplier is highlighted");
        shouldBeVisible(resultsContainer, "Results container");

        try {
            shouldBeVisible(filterAppliedTag, "Fahasa filter tag");
            logger.info("Fahasa supplier filter is highlighted");
            return true;
        } catch (Exception e) {
            logger.warn("Fahasa supplier filter is not highlighted: {}", e.getMessage());
            return false;
        }
    }

    @Step("Verify all prices are within range {minPrice} - {maxPrice}")
    public boolean areAllPricesWithinRange(int minPrice, int maxPrice) {
        logger.info("Verifying all prices are within range: {} - {}", minPrice, maxPrice);

        shouldBeVisible(resultsContainer, "Results container");

        if (productPrices.size() == 0) {
            logger.warn("No products found in results");
            return false;
        }

        for (SelenideElement priceElement : productPrices.asFixedIterable()) {
            String priceText = priceElement.getText().replace("đ", "").replace(".", "").trim();
            try {
                int price = Integer.parseInt(priceText);
                if (price < minPrice || price > maxPrice) {
                    logger.error("Price {} is out of range [{} - {}]", price, minPrice, maxPrice);
                    return false;
                }
                logger.debug("Price {} is within range", price);
            } catch (NumberFormatException e) {
                logger.error("Failed to parse price: {}", priceText);
                return false;
            }
        }

        logger.info("All prices are within the specified range");
        return true;
    }

    @Step("Get count of displayed products")
    public int getProductCount() {
        logger.info("Getting count of displayed products");
        int count = productPrices.size();
        logger.info("Found {} products in results", count);
        return count;
    }

    @Step("Verify search results are displayed")
    public boolean areResultsDisplayed() {
        logger.info("Verifying search results are displayed");
        return isElementDisplayed(resultsContainer, "Results container") &&
               productPrices.size() > 0;
    }
}
