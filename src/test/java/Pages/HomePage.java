package Pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private Page page;
	//private final String recurtimentlink="span[text='Recruitment']";
	
	 private final String recurtimentlink="a[href$='/web/index.php/recruitment/viewRecruitmentModule']";
	
	public HomePage(Page page) {
        this.page = page;
    }
	
	public void clickrecurtiment() {
		//page.click(recurtimentlink);
		page.locator(recurtimentlink).click();
	}
	
}
