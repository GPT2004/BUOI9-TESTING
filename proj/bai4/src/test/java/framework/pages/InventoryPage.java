package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import framework.base.BasePage;

/**
 * InventoryPage - Trang danh sách sản phẩm.
 */
public class InventoryPage extends BasePage {
    @FindBy(css = ".inventory_container")
    private WebElement inventoryContainer;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Kiểm tra xem inventory container có hiển thị không.
     */
    public boolean isLoaded() {
        try {
            return inventoryContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Lấy URL hiện tại.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Lấy item đầu tiên rồi thêm vào giỏ hàng.
     */
    public InventoryPage addFirstItemToCart() {
        WebElement addButton = driver.findElement(
                org.openqa.selenium.By.xpath("//button[contains(@data-test, 'add-to-cart')]"));
        waitAndClick(addButton);
        return this;
    }

    /**
     * Lấy số lượng item trong giỏ hàng.
     */
    public int getCartItemCount() {
        try {
            WebElement cartBadge = driver.findElement(
                    org.openqa.selenium.By.xpath("//span[@class='shopping_cart_badge']"));
            String count = getText(cartBadge);
            return Integer.parseInt(count);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Click vào giỏ hàng để đi trang Cart.
     */
    public CartPage goToCart() {
        WebElement cartLink = driver.findElement(
                org.openqa.selenium.By.xpath("//a[@class='shopping_cart_link']"));
        waitAndClick(cartLink);
        return new CartPage(driver);
    }
}
