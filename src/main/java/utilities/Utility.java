package utilities;

import org.openqa.selenium.WebDriver;

import base.drivemanage.DriverManager;

public class Utility {
	
	public static WebDriver getUtilityDriver() {
		return DriverManager.getDriver();
	}

}
