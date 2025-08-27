package enums;

/**
 * Environment types for different testing environments
 */
public enum Environment {
    DEV("dev", "https://dev.tiki.vn"),
    QA("qa", "https://qa.tiki.vn"),
    STAGING("staging", "https://staging.tiki.vn"),
    PROD("prod", "https://tiki.vn");

    private final String environmentName;
    private final String baseUrl;

    Environment(String environmentName, String baseUrl) {
        this.environmentName = environmentName;
        this.baseUrl = baseUrl;
    }

    public String getEnvironmentName() {
        return environmentName;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public static Environment fromString(String env) {
        for (Environment environment : Environment.values()) {
            if (environment.environmentName.equalsIgnoreCase(env)) {
                return environment;
            }
        }
        return PROD; // Default to production
    }
}
