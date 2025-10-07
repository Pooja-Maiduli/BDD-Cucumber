package ApplicationHooks;

import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Utils.configFileReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	private driverFactory df;
	private WebDriver driver;
	private configFileReader cfr;
	private Properties prop;
	
	@Before(order=0)
	public void readProp() throws FileNotFoundException {
		cfr=new configFileReader();
		prop=cfr.init_prop();
	}
	
	@Before(order=1)
	public void launchbrowser() {
		String browser=prop.getProperty("browser");
		df=new driverFactory();
		driver=df.init_driver(browser);
	}
	
	
	@After(order=0)
	public void quitBrowser() {
		driver.quit();
	}
	
	/*
	@After(order=1)
	public void teardown(Scenario Scenario) {
		if (Scenario.isFailed()) {
			String screenshotName= Scenario.getName().replace(" ","_");
			byte[] sourcePath=((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			Scenario.attach(sourcePath, "image/png", screenshotName);
		}
		
		
	}
	*/

}
