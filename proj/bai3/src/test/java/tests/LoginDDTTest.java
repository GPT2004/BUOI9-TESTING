package tests;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.List;

import org.testng.Assert;
import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.models.LoginCaseData;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;
import framework.utils.ExcelReader;

public class LoginDDTTest extends BaseTest implements ITest {
    private static final String EXCEL_PATH = Path.of("src", "test", "resources", "testdata", "login_data.xlsx").toString();
    private final ThreadLocal<String> testName = new ThreadLocal<>();

    @Override
    public String getTestName() {
        return testName.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setDynamicTestName(Object[] data, Method method) {
        if (data != null && data.length > 0 && data[0] instanceof LoginCaseData caseData) {
            testName.set(caseData.getDescription() + " [" + caseData.getSheetName() + "]");
        } else {
            testName.set(method.getName());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void clearTestName() {
        testName.remove();
    }

    @DataProvider(name = "smokeLoginData")
    public Object[][] smokeLoginData() {
        return ExcelReader.getData(EXCEL_PATH, "SmokeCases");
    }

    @DataProvider(name = "regressionLoginData")
    public Object[][] regressionLoginData(ITestContext context) {
        List<String> includedGroups = List.of(context.getIncludedGroups());
        if (includedGroups.contains("smoke") && !includedGroups.contains("regression")) {
            return ExcelReader.getData(EXCEL_PATH, "SmokeCases");
        }
        return ExcelReader.getData(EXCEL_PATH, List.of("SmokeCases", "NegativeCases", "BoundaryCases"));
    }

    @Test(groups = "smoke", dataProvider = "smokeLoginData")
    public void testLoginSmoke(LoginCaseData data) {
        InventoryPage inventoryPage = new LoginPage(getDriver()).login(data.getUsername(), data.getPassword());
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains(data.getExpectedUrl()),
            "URL thực tế không chứa expected_url từ Excel");
    }

    @Test(groups = "regression", dataProvider = "regressionLoginData")
    public void testLoginRegression(LoginCaseData data) {
        if ("SmokeCases".equals(data.getSheetName())) {
            InventoryPage inventoryPage = new LoginPage(getDriver()).login(data.getUsername(), data.getPassword());
            Assert.assertTrue(inventoryPage.getCurrentUrl().contains(data.getExpectedUrl()),
                "URL thực tế không chứa expected_url từ Excel");
            return;
        }

        LoginPage loginPage = new LoginPage(getDriver()).loginExpectingFailure(data.getUsername(), data.getPassword());
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected error message nhưng không hiển thị");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains(data.getExpectedError().toLowerCase()),
            "Nội dung lỗi không khớp expected_error từ Excel");
    }
}
