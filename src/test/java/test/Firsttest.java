package test;

import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.BindOptions;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import Base.BaseTest;

public class Firsttest extends BaseTest{

	@Test
	public void verifytitle() {
		page.navigate("https://www.google.com/");
		System.out.println(page.title());
	}
	
	
	/*public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			
		try (Playwright playwright = Playwright.create()) {
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = browser.newPage();
			page.navigate("https://www.google.com/");
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot.png")));
			System.out.println(page.title());
			browser.close();
		}

	}*/

}
