package framework.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Lớp nền tảng cho tất cả Page Object.
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Chờ phần tử click được rồi click. */
    protected void waitAndClick(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    /** Chờ phần tử hiển thị rồi clear + nhập text. */
    protected void waitAndType(WebElement element, String text) {
        WebElement target = wait.until(ExpectedConditions.visibilityOf(element));
        target.clear();
        target.sendKeys(text);
    }

    /** Chờ hiển thị rồi lấy text đã trim. */
    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
    }

    /**
     * Kiểm tra hiển thị theo locator, có xử lý stale element.
     */
    protected boolean isElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    /** Chờ hiển thị rồi cuộn tới element. */
    protected void scrollToElement(WebElement element) {
        WebElement target = wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", target);
    }

    /** Chờ trang load xong theo readyState. */
    protected void waitForPageLoad() {
        wait.until(webDriver -> "complete".equals(
            ((JavascriptExecutor) webDriver).executeScript("return document.readyState")));
    }

    /** Chờ hiển thị rồi lấy attribute. */
    protected String getAttribute(WebElement element, String attributeName) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getAttribute(attributeName);
    }
}
