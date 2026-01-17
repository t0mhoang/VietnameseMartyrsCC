package base.drivemanage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager  {
	
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static void setDriver(String browserName) {
		
		WebDriver drv;
		
		switch(browserName.toLowerCase()) {
		case "chrome":
			drv = new ChromeDriver();
			break;
		case "firefox":
			drv = new FirefoxDriver();
			break;
		case "edge":
			drv = new EdgeDriver();
			break;
		default:
			throw new IllegalArgumentException("Browser NOT Supported: " + browserName);
		}
		drv.manage().window().maximize();
		driver.set(drv);	
	}
	
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	public static void quitDriver() {
		if(driver.get() !=null) {
			driver.get().quit();
			driver.remove();
		}
	}

}