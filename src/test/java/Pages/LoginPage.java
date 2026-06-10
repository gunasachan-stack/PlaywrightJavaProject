package Pages;

import com.microsoft.playwright.Page;

public class LoginPage {
		private Page page;
		
		private final String emailidloginpage ="input[name='username']";
		private final String passwordloginpage ="input[name='password']";
		private final String loginbuttonloginpage ="button[type='submit']";
		
		public LoginPage(Page page) {
            this.page = page;
        }
		
		public void addusername(String username) {
			page.fill(emailidloginpage,username);		
			
			
		}

		public void addpassword(String password) {
			page.fill(passwordloginpage,password);		

		}
		
		public void clicklogin() {
			page.click(loginbuttonloginpage);
		}
		
		public void login(String username, String password) {
			page.fill(emailidloginpage,username);		
			page.fill(passwordloginpage,password);	
			page.click(loginbuttonloginpage);
		}
		
}
