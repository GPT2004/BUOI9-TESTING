package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import framework.base.BasePage;

/**
 * LoginPage - Đăng nhập vào saucedemo.com
 */
public class LoginPage extends BasePage {
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Nhập username và password, click login.
     */
    public InventoryPage login(String username, String password) {
        waitAndType(usernameField, username);
        waitAndType(passwordField, password);
        waitAndClick(loginButton);
        waitForPageLoad();
        return new InventoryPage(driver);
    }

    /**
     * Nhập username và password, click login nhưng không chuyển trang (dùng cho test lỗi).
     */
    public LoginPage loginExpectingFailure(String username, String password) {
        waitAndType(usernameField, username);
        waitAndType(passwordField, password);
        waitAndClick(loginButton);
        return this;
    }

    /**
     * Lấy text lỗi từ thẻ error.
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    /**
     * Kiểm tra xem thẻ error có hiển thị không.
     */
    public boolean isErrorDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
