package steps;

import io.cucumber.java.en.Given;
import pagesLayer.ContactPage;

public class contactPageSteps {

	ContactPage contactPage;
	
public contactPageSteps(ContactPage contactPage) {
	this.contactPage = contactPage;
}

@Given("user click on contact link")
public void user_click_on_contact_link() {
contactPage.clickOnContactLink();
	
}
   
@Given("user click on create button")
public void user_click_on_create_button() {
	contactPage.clickOnCreateButton();
	
}
}
