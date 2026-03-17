package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.pages.LoginPage;

public class ParallelSmokeTest extends BaseTest {

    @Test(description = "Kiểm tra trang login load được ở thread 1")
    public void verifyLoginPageLoad_case1() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        Assert.assertEquals(loginPage.getUsernamePlaceholder(), "Username");
    }

    @Test(description = "Kiểm tra trang login load được ở thread 2")
    public void verifyLoginPageLoad_case2() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        Assert.assertEquals(loginPage.getUsernamePlaceholder(), "Username");
    }

    @Test(description = "Kiểm tra trang login load được ở thread 3")
    public void verifyLoginPageLoad_case3() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        Assert.assertEquals(loginPage.getUsernamePlaceholder(), "Username");
    }
}
