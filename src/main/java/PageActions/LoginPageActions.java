package PageActions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import PageObjects.LoginPage;
import Utility.BaseClass;

public class LoginPageActions extends BaseClass {
	private WebDriver driver ;
	private LoginPage lp;
	
	public LoginPageActions(WebDriver driver) {
		this.driver =driver;
		lp = new LoginPage(driver);
		
	}
	
	public void enterUsername(String name) {
		enterText(lp.getUsername(), name);
	}
	
	public void enterPassword(String password) {
		enterText(lp.getPassword(), password);
	}
	
	public void clickOnLoginBtn() {
		clickOnElement(lp.getLogin());
	}
	
}
