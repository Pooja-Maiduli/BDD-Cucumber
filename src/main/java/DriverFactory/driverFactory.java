package DriverFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class driverFactory {
	public WebDriver driver;
    public static ThreadLocal<WebDriver> tldriver=new ThreadLocal<>();
    
    /* This method is used to initiaize driver on the basis of given driver*/
    
    public WebDriver init_driver(String browser) {
    	System.out.println("browser is "+browser);
    	if(browser.equals("chrome")) {
    		WebDriverManager.chromedriver().setup();
    		tldriver.set(new ChromeDriver());
    	}
    	else if(browser.equals("firefox")) {
    		WebDriverManager.firefoxdriver().setup();
    		tldriver.set(new FirefoxDriver());
    	}
    	else if(browser.equals("edge")) {
    		WebDriverManager.edgedriver().setup();
    		tldriver.set(new EdgeDriver());
    	}
    	else {
    		System.out.println("please enter correct browser "+browser);
    	}
    getDriver().manage().deleteAllCookies();
    getDriver().manage().window().maximize();
    return getDriver();
    	
    }
    
    /* This methof is used to ger the driver with threadlocal*/
    public static synchronized WebDriver getDriver() {
    	return tldriver.get();
    	
    }
    
    
   

}
