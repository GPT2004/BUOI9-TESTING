package framework.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static volatile ConfigReader instance;

    private final Properties properties = new Properties();
    private final String env;

    private ConfigReader() {
        this.env = System.getProperty("env", "dev").trim().toLowerCase();
        String fileName = "config-" + env + ".properties";

        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new IllegalStateException("Không tìm thấy file config: " + fileName);
            }
            properties.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Không thể load config cho env: " + env, e);
        }
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    public static void reset() {
        synchronized (ConfigReader.class) {
            instance = null;
        }
    }

    public String getEnv() {
        return env;
    }

    public String getBaseUrl() {
        return getRequired("base.url");
    }

    public int getExplicitWait() {
        return Integer.parseInt(getRequired("explicit.wait"));
    }

    public int getRetryCount() {
        return Integer.parseInt(getRequired("retry.count"));
    }

    private String getRequired(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Thiếu cấu hình bắt buộc: " + key + " trong env=" + env);
        }
        return value.trim();
    }
}
