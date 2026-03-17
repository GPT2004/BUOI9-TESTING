package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.pages.CartPage;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;

public class CartTest extends BaseTest {

    @Test(description = "Fluent interface: login().addFirstItemToCart().goToCart() hoạt động")
    public void fluentFlow_shouldWork() {
        CartPage cartPage = new LoginPage(getDriver())
            .login("standard_user", "secret_sauce")
            .addFirstItemToCart()
            .goToCart();

        Assert.assertEquals(cartPage.getItemCount(), 1);
    }

    @Test(description = "Thêm item theo tên và kiểm tra có trong giỏ")
    public void addItemByName_shouldAppearInCart() {
        String itemName = "Sauce Labs Backpack";

        CartPage cartPage = new LoginPage(getDriver())
            .login("standard_user", "secret_sauce")
            .addItemByName(itemName)
            .goToCart();

        Assert.assertTrue(cartPage.getItemNames().contains(itemName));
    }

    @Test(description = "Giỏ rỗng trả về 0 và không throw khi removeFirstItem")
    public void emptyCart_shouldReturnZero() {
        CartPage cartPage = new LoginPage(getDriver())
            .login("standard_user", "secret_sauce")
            .goToCart()
            .removeFirstItem();

        Assert.assertEquals(cartPage.getItemCount(), 0);
    }
}
