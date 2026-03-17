package framework.factory;

import java.nio.file.Files;
import java.nio.file.Path;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {
    private static final String LOCAL_EDGE_DRIVER = "D:\\Download\\edgedriver_win64\\msedgedriver.exe";

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browser) {
        String browserName = browser == null ? "edge" : browser.toLowerCase();
        return switch (browserName) {
            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                yield new ChromeDriver();
            }
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                yield new FirefoxDriver();
            }
            default -> {
                if (System.getProperty("webdriver.edge.driver") == null && Files.exists(Path.of(LOCAL_EDGE_DRIVER))) {
                    System.setProperty("webdriver.edge.driver", LOCAL_EDGE_DRIVER);
                }
                if (System.getProperty("webdriver.edge.driver") == null) {
                    WebDriverManager.edgedriver().setup();
                }
                yield new EdgeDriver();
            }
        };
    }
}
