package StepDefinitions;

import PageActions.LoginPageActions;
import Utility.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginScenario extends BaseClass{

	LoginPageActions lpa = new LoginPageActions(BaseClass.driver);
	
	@Given("User opens the application")
	public void user_opens_the_application() {
	  driver.get("https://adactinhotelapp.com/"); 
	}

	@Given("User entered username {string} in the field")
	public void user_entered_username_name_in_the_field(String name) {
	    lpa.enterUsername(name);
	}

	@Given("User entered password {string} in the field")
	public void user_entered_password_password_in_the_field(String password) {
		lpa.enterPassword(password);
	}
	@Given("User clicked on the login btn")
	public void user_clicked_on_the_login_btn() {
	   lpa.clickOnLoginBtn();
	}

//	@Then("User got logged into the application")
//	public void user_got_logged_into_the_application() {
//	    System.out.println(lpa.getSearchPageTitle());
//	}








}
