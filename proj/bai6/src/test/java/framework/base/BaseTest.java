package framework.base;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import framework.config.ConfigReader;
import framework.factory.DriverFactory;

public abstract class BaseTest {
    private final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser", "env"})
    public void setUp(@Optional("edge") String browser, @Optional("dev") String env) {
        String activeEnv = System.getProperty("env", env);
        System.setProperty("env", activeEnv);

        ConfigReader.reset();
        ConfigReader config = ConfigReader.getInstance();

        System.out.println("Dang dung moi truong: " + config.getEnv());
        System.out.println("explicit.wait = " + config.getExplicitWait());
        System.out.println("retry.count = " + config.getRetryCount());

        WebDriver driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get(config.getBaseUrl());
        driverThreadLocal.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        WebDriver driver = getDriver();
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            saveScreenshot(driver, result.getName());
        }
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }

    private void saveScreenshot(WebDriver driver, String testName) {
        try {
            byte[] screenshotData = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path screenshotDir = Path.of("target", "screenshots");
            Files.createDirectories(screenshotDir);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            Files.write(screenshotDir.resolve(testName + "_" + timestamp + ".png"), screenshotData);
        } catch (IOException exception) {
            throw new RuntimeException("Không thể lưu screenshot", exception);
        }
    }
}
