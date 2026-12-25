package utils;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

// Registered in META-INF/services so it also runs for single tests started from an IDE or -Dtest.
public class ReportListener implements ITestListener, ISuiteListener {

    private static final String EXTENT_TEST = "extentTest";

    @Override
    public void onTestStart(ITestResult result) {
        result.setAttribute(EXTENT_TEST, ExtentManager.getInstance().createTest(displayName(result)));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        reportFor(result).pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = reportFor(result);
        test.fail(result.getThrowable());

        if (result.getInstance() instanceof BaseTest uiTest) {
            attachScreenshot(test, uiTest.getDriver(), result.getName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = reportFor(result);

        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        } else {
            test.skip("Test Skipped");
        }
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentManager.getInstance().flush();
    }

    // Data-driven tests name the case in their first parameter.
    private String displayName(ITestResult result) {
        Object[] parameters = result.getParameters();
        return parameters.length == 0 ? result.getName() : result.getName() + " [" + parameters[0] + "]";
    }

    private ExtentTest reportFor(ITestResult result) {
        return (ExtentTest) result.getAttribute(EXTENT_TEST);
    }

    private void attachScreenshot(ExtentTest test, WebDriver driver, String testName) {
        try {
            test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver, testName));
        } catch (RuntimeException e) {
            // A crashed browser must not hide the original test failure.
            test.warning("Could not capture screenshot: " + e.getMessage());
        }
    }
}
