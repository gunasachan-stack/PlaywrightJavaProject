package test;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import Base.BaseTest;

public class LoginTest extends BaseTest{

	@Test
	public void test() {
		
		 page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
	    /*  page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Recruitment")).click();
	      page.locator(".oxd-icon.bi-caret-down-fill.oxd-select-text--arrow").first().click();
	      page.getByText("Account Assistant").click();
	      page.locator("div:nth-child(2) > .oxd-input-group > div:nth-child(2) > .oxd-select-wrapper > .oxd-select-text > .oxd-select-text--after > .oxd-icon").click();
	      page.getByText("Junior Account Assistant").click();
	      page.locator("div:nth-child(3) > .oxd-input-group > div:nth-child(2) > .oxd-select-wrapper > .oxd-select-text > .oxd-select-text--after > .oxd-icon").click();
	      page.getByRole(AriaRole.LISTBOX).getByText("Richard Johnson").click();
	      page.locator("div:nth-child(4) > .oxd-input-group > div:nth-child(2) > .oxd-select-wrapper > .oxd-select-text > .oxd-select-text--after > .oxd-icon").click();
	      page.getByRole(AriaRole.LISTBOX).getByText("Application Initiated").click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
	      */
	}
}
