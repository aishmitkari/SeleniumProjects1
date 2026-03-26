package stepDefinations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CogmentoPageSteps {
static WebDriver driver;	

@Given("user should be on login page")
public void user_should_be_on_login_page() {
	driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	driver.get("https://ui.cogmento.com/");


   
}

@Given("user enter username and password")
public void user_enter_username_and_password() {
	driver.findElement(By.name("email")).sendKeys("prafulp1010@gmail.com");

	driver.findElement(By.name("password")).sendKeys("Pr@ful0812"); 
   
}

@Given("user click on login button")
public void user_click_on_login_button() {
	driver.findElement(By.xpath("//div[text()='Login']")).click();


   
}

//@Then("user is on home page and validate home page title")
//public void user_is_on_home_page_and_validate_home_page_title() {
//	String actualTitle = driver.getTitle();
//
//	Assert.assertEquals(actualTitle, "Free CRM");
//
//
//   
//}

@Given("user click on contact link")
public void user_click_on_contact_link() {
	driver.findElement(By.xpath("//a[@href='/contacts']")).click();
   
}

@Given("user click on create button")
public void user_click_on_create_button() {
	driver.findElement(By.xpath("//a[@href='/contacts/new']")).click();


   
}

@When("user enter first name and last name")
public void user_enter_first_name_and_last_name() {

	driver.findElement(By.name("first_name")).sendKeys("Roshhi");

	driver.findElement(By.name("last_name")).sendKeys("Adani");


}

@When("user enter email and description")
public void user_enter_email_and_description() {
	driver.findElement(By.xpath("//label[text()='Email']/following-sibling::div/descendant::input[@name='value']"))
	.sendKeys("roshni@gmail.com");

driver.findElement(By.name("description")).sendKeys("this new contact");

}

@When("user click on save button")
public void user_click_on_save_button() {
	driver.findElement(By.xpath("//button[text()='Save']")).click();

   
}

@Then("verify created contact")
public void verify_created_contact() {

	boolean contactCreated = driver.findElement(By.xpath("//span[@class='selectable ']")).isDisplayed();

	Assert.assertTrue(contactCreated);
   
}


@Given("user click on deals link")
public void user_click_on_deals_link() {
     driver.findElement(By.xpath("//i[@class='money icon']/following-sibling::span")).click();
  
}

@Given("user click on create button in deals page")
public void user_click_on_create_button_in_deals_page() {
     driver.findElement(By.xpath("//button[text()='Create']")).click();
  
}

@When("user enter deals name and description")
public void user_enter_deals_name_and_description() {
     
	 driver.findElement(By.xpath("//input[@name='title']")).sendKeys("Watches");
	 driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("Branded Watches are available");
}

@When("user click on save button in deals page")
public void user_click_on_save_button_in_deals_page() {
	driver.findElement(By.xpath("//button[text()='Save']")).click();
  
}

@Then("user verify creadted new deals")
public void user_verify_creadted_new_deals() {
	boolean dealsCreated = driver.findElement(By.xpath("//span[@class='selectable ']")).isDisplayed();

	Assert.assertTrue(dealsCreated);
   
  
}


@Given("user click on Companies link")
public void user_click_on_companies_link() {
       driver.findElement(By.xpath("//a[@href='/companies']")).click();
   
}
@Given("user click on create button in Companies page")
public void user_click_on_create_button_in_companies_page() {
	 driver.findElement(By.xpath("//button[text()='Create']")).click();
     
}
@When("user enter Companies name and description")
public void user_enter_companies_name_and_description() {
	 driver.findElement(By.name("name")).sendKeys("TATA");
	 driver.findElement(By.name("description")).sendKeys("MNC Consultancy");
     
}
@When("user click on save button in Companies page")
public void user_click_on_save_button_in_companies_page() {
	 driver.findElement(By.xpath("//button[text()='Save']")).click();
     
}
@Then("user verify creadted new Companies")
public void user_verify_creadted_new_companies() {
	boolean companyCreated = driver.findElement(By.xpath("//span[@class='selectable ']")).isDisplayed();

	Assert.assertTrue(companyCreated);  
     
}



}
