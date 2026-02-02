package config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Test Configuration
 * Loads environment variables and provides configuration values
 */
public class TestConfig {

    private static final Dotenv dotenv = Dotenv.configure()
        .ignoreIfMissing()
        .load();

    public static final String BASE_URL = getEnv("BASE_URL", "https://devsfit.vvdntech.com/api-node/testcases");
    public static final String API_KEY = getEnv("API_KEY", "");
    public static final String AUTH_TOKEN = getEnv("AUTH_TOKEN", "");
    public static final int TIMEOUT = Integer.parseInt(getEnv("TIMEOUT", "30000"));

    private static String getEnv(String key, String defaultValue) {
        String value = dotenv.get(key);
        return value != null ? value : defaultValue;
    }
}
