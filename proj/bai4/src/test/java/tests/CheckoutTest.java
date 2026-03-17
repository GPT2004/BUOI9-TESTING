package tests;

import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.models.CheckoutData;
import framework.pages.CartPage;
import framework.pages.CheckoutPage;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;
import framework.utils.TestDataFactory;

/**
 * CheckoutTest - Dùng TestDataFactory sinh dữ liệu ngẫu nhiên.
 * Chạy 2 lần, mỗi lần sinh dữ liệu khác nhau.
 */
public class CheckoutTest extends BaseTest {
    private static final String STANDARD_USER = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    /**
     * Test checkout lần thứ 1 với dữ liệu ngẫu nhiên sinh từ Faker.
     */
    @Test(groups = "regression")
    public void testCheckoutFirstRun() {
        performCheckout("Checkout Run 1");
    }

    /**
     * Test checkout lần thứ 2 với dữ liệu ngẫu nhiên sinh từ Faker.
     * Dữ liệu sẽ khác với run 1 vì Faker sinh ngẫu nhiên.
     */
    @Test(groups = "regression")
    public void testCheckoutSecondRun() {
        performCheckout("Checkout Run 2");
    }

    /**
     * Hàm helper để thực hiện checkout flow.
     */
    private void performCheckout(String runName) {
        // Login
        LoginPage loginPage = new LoginPage(getDriver());
        InventoryPage inventoryPage = loginPage.login(STANDARD_USER, PASSWORD);
        
        // Add item to cart
        inventoryPage.addFirstItemToCart();
        int cartCount = inventoryPage.getCartItemCount();
        System.out.println(runName + " - Items in cart: " + cartCount);

        // Go to cart
        CartPage cartPage = inventoryPage.goToCart();
        int itemsInCart = cartPage.getItemCount();
        System.out.println(runName + " - Cart items: " + itemsInCart);

        // Sinh dữ liệu ngẫu nhiên từ TestDataFactory
        String firstName = TestDataFactory.randomFirstName();
        String lastName = TestDataFactory.randomLastName();
        String postalCode = TestDataFactory.randomPostalCode();

        CheckoutData checkoutData = new CheckoutData(firstName, lastName, postalCode);
        System.out.println(runName + " - Checkout Data: " + checkoutData);

        // Go to checkout và fill info
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.fillCheckoutInfo(checkoutData);

        // Finish checkout
        checkoutPage.finishCheckout();
        System.out.println(runName + " - Checkout completed successfully!");
    }
}
