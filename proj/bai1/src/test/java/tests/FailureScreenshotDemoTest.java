package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import framework.base.BaseTest;

public class FailureScreenshotDemoTest extends BaseTest {

    @Test(groups = "demo-fail", description = "Test fail có chủ đích để kiểm tra screenshot trong target/screenshots")
    public void failIntentionallyForScreenshot() {
        Assert.assertTrue(false, "Fail có chủ đích để xác minh cơ chế chụp màn hình của BaseTest");
    }
}
