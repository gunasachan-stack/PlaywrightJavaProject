package Base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import Utils.ExtentManager;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
		
	@BeforeMethod
	public void setup(Method method) {
		//reporting
		extent =ExtentManager.getInstance();
		test=extent.createTest(method.getName());
		
		//browser setup		
		
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		page = browser.newPage();
		page.setDefaultTimeout(4000);
		System.out.println("This is setup method");
	}

	@AfterMethod
	public void teardown(ITestResult result) {
		
		if (result.getStatus()== ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            String screenshotPath = Utils.ScreenShotUtils.takeScreenshot(page, result.getName());
           
            System.out.println("Screenshot saved at: " + screenshotPath);
            String projectpath=System.getProperty("user.dir");
    		String absolutescreenshotpath=projectpath+"/"+screenshotPath;
            System.out.println("Absolute Screenshot path: " + absolutescreenshotpath);
            
            test.addScreenCaptureFromPath(screenshotPath);
            
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped");
        }
				
		extent.flush();
		
		
		if (browser != null) {
            browser.close();
        }
		if (playwright != null) {
            playwright.close();
        }
		System.out.println("This is teardown method");
	}
	
}
