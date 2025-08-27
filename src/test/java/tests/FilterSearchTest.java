package tests;

import constants.AppConstants;
import io.qameta.allure.*;

import static com.codeborne.selenide.Selenide.sleep;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FilterDialogPage;
import pages.NhaSachTikiPage;
import pages.ResultGridPage;

/**
 * Test Case 001: Verify user can filter search condition for product
 */
@Epic("Tiki E-commerce Automation")
@Feature("Product Search and Filtering")
public class FilterSearchTest extends BaseTest {

    @Test(description = "Verify user can filter search condition for product")
    @Story("Product Filtering")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that user can successfully filter products by supplier and price range")
    public void testFilterSearchCondition() {

        // Step 1: Navigate to "TIKI" website
        homePage.navigateToTiki();

        // Step 2: Select left menu Nhà Sách Tiki
        NhaSachTikiPage nhaSachPage = homePage.clickNhaSachTikiMenu();

        // sleep(100000);
       // Step 3: Verify: Breadcrumb is "Trang chủ > Nhà Sách Tiki"
       verifyBreadcrumb(nhaSachPage);

       // Step 4: Click on Tất cả button under Tất cả sản phẩm section
       FilterDialogPage filterDialog = nhaSachPage.clickAllProductsButton();

//        // Step 5: Verify: "Tất cả bộ lọc" dialog is displayed
//        verifyFilterDialogDisplayed(filterDialog);
//
//        // Step 6: Check on Nhà cung cấp "Nhà sách Fahasa" checkbox
//        // Step 7: Enter price range 60.000 - 140.000, then select Xem Kết quả button
//        ResultGridPage resultGrid = filterDialog.applyFilters();
//
//        // Step 8: Verify: "Nhà cung cấp "Nhà sách Fahasa"" is highlighted
//        verifyFahasaSupplierHighlighted(resultGrid);
//
//        // Step 9: Verify: Price of all displayed items in the result grid is within the range 60.000đ - 140.000đ
//        verifyPriceRange(resultGrid);
    }

    @Step("Verify breadcrumb is correct")
    private void verifyBreadcrumb(NhaSachTikiPage nhaSachPage) {
        logger.info("Verifying breadcrumb text");
        boolean isBreadcrumbCorrect = nhaSachPage.verifyBreadcrumb();
        Assert.assertTrue(isBreadcrumbCorrect,
            "Breadcrumb should be: " + AppConstants.EXPECTED_BREADCRUMB);
        logger.info("Breadcrumb verification passed");
    }

    @Step("Verify filter dialog is displayed")
    private void verifyFilterDialogDisplayed(FilterDialogPage filterDialog) {
        logger.info("Verifying filter dialog is displayed");
        boolean isDialogDisplayed = filterDialog.isFilterDialogDisplayed();
        Assert.assertTrue(isDialogDisplayed,
            "Filter dialog '" + AppConstants.ALL_FILTERS_DIALOG_TITLE + "' should be displayed");
        logger.info("Filter dialog verification passed");
    }

    @Step("Verify Fahasa supplier is highlighted")
    private void verifyFahasaSupplierHighlighted(ResultGridPage resultGrid) {
        logger.info("Verifying Fahasa supplier is highlighted");
        boolean isFahasaHighlighted = resultGrid.isFahasaHighlighted();
        Assert.assertTrue(isFahasaHighlighted,
            "Fahasa supplier should be highlighted in results");
        logger.info("Fahasa supplier highlighting verification passed");
    }

    @Step("Verify all prices are within range")
    private void verifyPriceRange(ResultGridPage resultGrid) {
        logger.info("Verifying all prices are within range {} - {}",
                   AppConstants.MIN_PRICE, AppConstants.MAX_PRICE);

        // First verify that results are displayed
        boolean areResultsDisplayed = resultGrid.areResultsDisplayed();
        Assert.assertTrue(areResultsDisplayed, "Search results should be displayed");

        // Then verify price range
        boolean arePricesInRange = resultGrid.areAllPricesWithinRange(
            AppConstants.MIN_PRICE, AppConstants.MAX_PRICE);
        Assert.assertTrue(arePricesInRange,
            "All prices should be within range " + AppConstants.MIN_PRICE + " - " + AppConstants.MAX_PRICE);

        // Log product count for reference
        int productCount = resultGrid.getProductCount();
        logger.info("Verified {} products within price range", productCount);
        logger.info("Price range verification passed");
    }
}
