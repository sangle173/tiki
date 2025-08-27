# Tiki Automation Framework

This is a comprehensive Maven Selenide automation framework for testing the Tiki e-commerce website.

## Technologies Used
- **Java 17** - Programming language
- **Selenide 7** - Web automation framework  
- **Selenium WebDriver 4** - Browser automation
- **TestNG** - Testing framework
- **Allure Report** - Test reporting
- **Maven** - Build automation
- **SLF4J + Logback** - Logging framework

## Framework Features
- **Page Object Model** design pattern
- **Enum-based configuration** for browsers, environments, and wait strategies
- **Property-based configuration** management
- **Three types of waits** (no hard sleeps)
- **Automatic screenshot and video capture** on test failures
- **Allure integration** with step-by-step reporting
- **Comprehensive logging** for each test step
- **Cross-browser support** (Chrome, Firefox, Edge)

## Project Structure
```
src/
├── main/java/
│   ├── constants/AppConstants.java      # Application constants
│   ├── driver/DriverFactory.java        # Browser management
│   ├── enums/                           # Enums for configuration
│   │   ├── BrowserType.java
│   │   ├── Environment.java
│   │   └── WaitStrategy.java
│   ├── pages/                           # Page Object Model
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── NhaSachTikiPage.java
│   │   ├── FilterDialogPage.java
│   │   └── ResultGridPage.java
│   └── utils/                           # Utility classes
│       ├── ConfigManager.java
│       └── WaitUtils.java
├── main/resources/
│   ├── config.properties                # Configuration file
│   └── logback.xml                      # Logging configuration
└── test/
    ├── java/
    │   ├── listeners/TestListener.java  # Test event handling
    │   └── tests/
    │       ├── BaseTest.java            # Base test class
    │       └── FilterSearchTest.java    # Test Case 001
    └── resources/testng.xml             # TestNG configuration
```

## Test Case 001: Product Filtering
The implemented test verifies:
1. Navigation to Tiki website
2. Accessing Nhà Sách Tiki section
3. Breadcrumb verification
4. Filter dialog functionality
5. Supplier filter (Fahasa) application
6. Price range filtering (60,000đ - 140,000đ)
7. Results validation

## Running Tests

### Prerequisites
- Java 17 installed
- Maven installed
- Chrome browser (default)

### Execute Tests
```bash
# Run all tests
mvn test

# Run with specific browser
mvn test -Dbrowser=chrome

# Run with specific environment
mvn test -Denvironment=prod

# Generate Allure report
mvn allure:report
mvn allure:serve
```

### Configuration
Edit `src/main/resources/config.properties` to customize:
- Browser settings
- Timeouts
- Environment URLs
- Recording options

## Logging
- Console and file logging enabled
- Log files stored in `logs/` directory
- Debug information for troubleshooting

## Reporting
- Allure reports with screenshots and videos
- Test execution logs
- Failure diagnostics with page source

## Browser Support
- Chrome (default)
- Firefox
- Microsoft Edge
- Headless mode available
