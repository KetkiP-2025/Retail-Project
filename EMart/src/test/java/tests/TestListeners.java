package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import drivers.DriverManager;
import utilities.ExtentManager;

public class TestListeners implements ITestListener {
	private static final ExtentReports extent = ExtentManager.getInstance();

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {

		ExtentTest testcase = extent.createTest(result.getMethod().getMethodName());
		test.set(testcase);

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		test.get().log(Status.PASS, "Test Case passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {

		test.get().log(Status.FAIL, result.getThrowable());

	}

	@Override
	public void onTestSkipped(ITestResult result) {

		test.get().log(Status.SKIP, "Test Case skipped");
	}
	
	public void onFinish(ITestContext context) 
	{
		   extent.flush();
	}
	
}
