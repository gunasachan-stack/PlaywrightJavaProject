package Utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenShotUtils {
	
	public static String takeScreenshot(Page page, String testName) {
		
		
		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String screenshotPath = "test-output/screenshots/" + testName +"_"+timestamp+ ".png";
		String projectpath=System.getProperty("user.dir");
		String absolutepath=projectpath+"/"+screenshotPath;
		
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)).setFullPage(false));
		return screenshotPath;
	}

}
