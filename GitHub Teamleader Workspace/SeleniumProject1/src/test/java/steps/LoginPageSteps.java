package steps;

import baseLayer.BaseTest;
import io.cucumber.java.en.Given;
import pagesLayer.LoginPage;

public class LoginPageSteps {

	LoginPage loginPage;
	static BaseTest baseTest;
	
	public LoginPageSteps(BaseTest baseTest, LoginPage loginPage)
	{
		this.baseTest = baseTest;
		this.loginPage = loginPage;
	}
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
  
		baseTest.openUrl();
		
     
	}
	@Given("user enter username")
	public void user_enter_username() {
   
		loginPage.enterUsername("prafulp1010@gmail.com");
      
	}
	

@Given("user enter password")
public void user_enter_password() {
 
	loginPage.enterPassword("Pr@ful0812");
}
@Given("user click on login button")
public void user_click_on_login_button() {
  loginPage.clickOnLoginButton();
}


}
