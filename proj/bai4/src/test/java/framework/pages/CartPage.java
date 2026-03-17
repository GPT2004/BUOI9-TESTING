package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import framework.base.BasePage;

/**
 * CartPage - Trang giỏ hàng.
 */
public class CartPage extends BasePage {
    @FindBy(css = ".cart_list")
    private WebElement cartList;

    @FindBy(css = "[data-test='checkout']")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Lấy số lượng item trong giỏ hàng.
     */
    public int getItemCount() {
        try {
            return driver.findElements(
                    org.openqa.selenium.By.xpath("//div[@class='cart_item']")).size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Click checkout để đi trang CheckoutPage.
     */
    public CheckoutPage goToCheckout() {
        waitAndClick(checkoutButton);
        return new CheckoutPage(driver);
    }
}
