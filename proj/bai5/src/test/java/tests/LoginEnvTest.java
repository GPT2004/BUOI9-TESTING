package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;

public class LoginEnvTest extends BaseTest {

    @Test
    public void loginStandardUserSuccessfully() {
        LoginPage loginPage = new LoginPage(getDriver());
        assertTrue(loginPage.isLoginFormVisible(), "Login form không hiển thị");

        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");
        assertTrue(inventoryPage.isLoaded(), "Inventory page không load");
        assertTrue(inventoryPage.getCurrentUrl().contains("inventory"), "URL không đúng sau login");
    }
}
