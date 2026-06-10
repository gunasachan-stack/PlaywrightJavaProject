package test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;

public class LoginTest2 extends BaseTest{

	@Test
	public void loginTest1() {
		LoginPage loginpage=new LoginPage(page);
		HomePage homepage=new HomePage(page);
		
		test.info("navigating to login page");
		
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		test.info("Ädding name");
		loginpage.addusername("Admin");
		test.info("Adding password");
		loginpage.addpassword("admin123");
		test.info("Clicking on login button");
		loginpage.clicklogin();
		test.info("Clicking on recurtiment link");
		homepage.clickrecurtiment();
		
		test.info("all steps are completed");
		 
	}
	
	@Test
	public void loginTest2() {
		test.skip("skipping this test");
		throw new SkipException("skipping this test");
		 
	}
	
	@Test
	public void loginTest3() {
		LoginPage loginpage=new LoginPage(page);
		//HomePage homepage=new HomePage(page);
		
		test.info("navigating to login page");
		
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		test.info("Ädding name");
		loginpage.addusername("Admin");
		test.info("Adding password");
		loginpage.addpassword("admin123");
		test.info("Clicking on login button");
		loginpage.clicklogin();
		test.info("Clicking on recurtiment link");
		//homepage.clickrecurtiment();
		
		test.info("all steps are completed");
		 
	}
}
