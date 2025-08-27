package enums;

/**
 * Wait strategies for different scenarios
 */
public enum WaitStrategy {
    CLICKABLE("clickable"),
    VISIBLE("visible"),
    PRESENT("present"),
    INVISIBLE("invisible"),
    TEXT_TO_BE_PRESENT("textToBePresent"),
    ATTRIBUTE_TO_CONTAIN("attributeToContain");

    private final String strategy;

    WaitStrategy(String strategy) {
        this.strategy = strategy;
    }

    public String getStrategy() {
        return strategy;
    }
}
