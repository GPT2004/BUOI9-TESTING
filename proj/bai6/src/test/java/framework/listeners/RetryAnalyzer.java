package framework.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import framework.config.ConfigReader;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt = 0;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetry = ConfigReader.getInstance().getRetryCount();
        if (attempt < maxRetry) {
            attempt++;
            System.out.println("[RetryAnalyzer] RETRY lan " + attempt + " cho test: " + result.getName());
            return true;
        }
        return false;
    }
}
