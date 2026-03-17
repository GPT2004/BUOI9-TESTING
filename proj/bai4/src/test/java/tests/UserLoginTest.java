package tests;

import java.lang.reflect.Method;
import java.util.List;

import org.testng.ITest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.models.UserData;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;
import framework.utils.JsonReader;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/**
 * UserLoginTest - Dùng JSON file làm data source cho 5 test cases.
 * Kiểm tra cả SUCCESS và FAILURE cases.
 */
public class UserLoginTest extends BaseTest implements ITest {
    private static final String JSON_PATH = "src/test/resources/testdata/users.json";
    private ThreadLocal<String> testName = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setDynamicTestName(Object[] data, Method method) {
        if (data != null && data.length > 0 && data[0] instanceof UserData) {
            UserData userData = (UserData) data[0];
            testName.set(userData.getDescription());
        }
    }

    @Override
    public String getTestName() {
        return testName.get();
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        List<UserData> users = JsonReader.readUsers(JSON_PATH);
        return JsonReader.convertToDataProvider(users);
    }

    /**
     * Test đăng nhập với dữ liệu từ JSON file.
     * Kiểm tra SUCCESS nếu expectSuccess = true.
     * Kiểm tra FAILURE nếu expectSuccess = false.
     */
    @Test(dataProvider = "loginData", groups = "regression")
    public void testLoginWithJsonData(UserData userData) {
        LoginPage loginPage = new LoginPage(getDriver());

        if (userData.isExpectSuccess()) {
            // Case SUCCESS
            InventoryPage inventoryPage = loginPage.login(userData.getUsername(), userData.getPassword());
            assertTrue(inventoryPage.isLoaded(), 
                    "Inventory page không load thành công cho user: " + userData.getUsername());
            assertTrue(inventoryPage.getCurrentUrl().contains("inventory"),
                    "URL không chứa 'inventory' cho user: " + userData.getUsername());
        } else {
            // Case FAILURE
            loginPage.loginExpectingFailure(userData.getUsername(), userData.getPassword());
            boolean errorFound = loginPage.isErrorDisplayed();
            assertTrue(errorFound,
                    "Lỗi không hiển thị cho user: " + userData.getUsername());
        }
    }
}
