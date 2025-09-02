package StepDefinitions;

import Utility.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass{

	@Before
	public void setup() {
		driver = browserLaunch("Chrome");
		maximizeWindow();
	}
	@After(order =3)
	public void tearDown() {
		quit();
	}
	
}

