package constants;

/**
 * Application constants for Tiki automation
 */
public class AppConstants {

    // URLs
    public static final String BASE_URL = "https://tiki.vn";
    public static final String NHA_SACH_TIKI_URL = "/nha-sach-tiki";

    // Page Titles
    public static final String HOME_PAGE_TITLE = "Tiki - Mua hàng online giá tốt, hàng chuẩn, ship nhanh";
    public static final String NHASACH_PAGE_TITLE = "Nhà Sách Tiki";

    // Breadcrumb Text
    public static final String HOME_BREADCRUMB = "Trang chủ";
    public static final String NHASACH_BREADCRUMB = "Nhà Sách Tiki";
    public static final String EXPECTED_BREADCRUMB = HOME_BREADCRUMB + " > " + NHASACH_BREADCRUMB;

    // Filter Constants
    public static final String ALL_FILTERS_DIALOG_TITLE = "Tất cả bộ lọc";
    public static final String SUPPLIER_FAHASA = "Nhà sách Fahasa";
    public static final String HIGHLIGHTED_FAHASA_TEXT = "Nhà cung cấp \"Nhà sách Fahasa\"";
    public static final String VIEW_RESULTS_BUTTON = "Xem Kết quả";
    public static final String ALL_PRODUCTS_BUTTON = "Tất cả";

    // Test Data
    public static final int MIN_PRICE = 60000;
    public static final int MAX_PRICE = 140000;
    public static final String MIN_PRICE_STRING = "60.000";
    public static final String MAX_PRICE_STRING = "140.000";

    // Timeouts
    public static final int DEFAULT_TIMEOUT = 10;
    public static final int LONG_TIMEOUT = 30;
    public static final int SHORT_TIMEOUT = 5;

    // File Paths
    public static final String SCREENSHOTS_PATH = "target/screenshots/";
    public static final String VIDEOS_PATH = "target/videos/";
    public static final String REPORTS_PATH = "target/allure-results/";
}
