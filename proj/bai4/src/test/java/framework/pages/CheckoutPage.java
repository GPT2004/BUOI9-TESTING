package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import framework.base.BasePage;
import framework.models.CheckoutData;

/**
 * CheckoutPage - Trang thanh toán.
 */
public class CheckoutPage extends BasePage {
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Nhập dữ liệu checkout và continue.
     */
    public CheckoutPage fillCheckoutInfo(CheckoutData data) {
        waitAndType(firstNameField, data.getFirstName());
        waitAndType(lastNameField, data.getLastName());
        waitAndType(postalCodeField, data.getPostalCode());
        waitAndClick(continueButton);
        return this;
    }

    /**
     * Click finish button để hoàn thành đơn hàng.
     */
    public void finishCheckout() {
        waitAndClick(finishButton);
    }

    /**
     * Kiểm tra xem checkout info form có hiển thị không.
     */
    public boolean isCheckoutFormVisible() {
        try {
            return firstNameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
