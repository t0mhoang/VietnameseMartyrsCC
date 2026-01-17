package testbase;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import base.drivemanage.DriverManager;
import pages.HomePage;

public class BaseTest {
	
	protected HomePage homePage;
	private final String url = "https://cttdvn.net/";
	
	@Parameters("browser")
	@BeforeClass
	public void setUp(String browser) {
		DriverManager.setDriver(browser);
	}
	
	@BeforeMethod
	public void loadApp() {
		homePage = new HomePage();
		DriverManager.getDriver().get(url);;
	}
	
	@AfterMethod
	public void tearDown() {
		DriverManager.quitDriver();
	}

}
