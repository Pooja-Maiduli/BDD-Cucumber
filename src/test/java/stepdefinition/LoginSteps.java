package stepdefinition;

import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

import DriverFactory.driverFactory;
import PageObjectClasses.LoginPage;
import Utils.configFileReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginSteps {
	private LoginPage lp=new LoginPage(driverFactory.getDriver());
	private configFileReader prop=new configFileReader();
	
	@Given("user is on login page")
	public void user_is_on_login_page() throws FileNotFoundException {
		Properties p=prop.init_prop();
		driverFactory.getDriver().get(p.getProperty("url"));
	    }

	@Then("the title of page should be {string}")
	public void the_title_of_page_should_be(String ExpectedTitleName) {
	  String title= lp.pageTitle();
	  Assert.assertTrue(title.contains(ExpectedTitleName));
	}

	@Then("I enter UserID {string}")
	public void i_enter_user_id(String Email) {
		lp.enterEmail(Email);
	}

	@Then("I enter Password {string}")
	public void i_enter_password(String pwd) {
	    lp.enterPassword(pwd);
	}

	@Then("I click on Login Button")
	public void i_click_on_login_button() {
		lp.loginbtn();  
	}

	





	
}
