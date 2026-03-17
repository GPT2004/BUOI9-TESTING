package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "Login hợp lệ chuyển sang trang inventory")
    public void loginSuccess_shouldGoToInventory() {
        InventoryPage inventoryPage = new LoginPage(getDriver())
            .login("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isLoaded());
    }

    @Test(description = "User bị khóa hiển thị error")
    public void loginLockedUser_shouldShowError() {
        LoginPage loginPage = new LoginPage(getDriver())
            .loginExpectingFailure("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("locked out"));
    }

    @Test(description = "Username rỗng hiển thị lỗi bắt buộc")
    public void loginEmptyUsername_shouldShowRequiredError() {
        LoginPage loginPage = new LoginPage(getDriver())
            .loginExpectingFailure("", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("username is required"));
    }
}
