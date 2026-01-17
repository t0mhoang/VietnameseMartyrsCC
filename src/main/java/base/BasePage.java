package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.drivemanage.DriverManager;
import utilities.Waits;

public class BasePage {
	protected WebDriver driver = DriverManager.getDriver();
	private Waits wait = new Waits();
	
	private WebElement find(By locator) {
		return driver.findElement(locator);
	}
	
	protected void click(By locator) {
		wait.waitForVisibility(locator);
		find(locator).click();
	}
	
	protected void type(By locator, String text) {
		wait.waitForVisibility(locator);
		find(locator).sendKeys(text);
	}
	
	protected String getText(By locator) {
		wait.waitForVisibility(locator);
		return find(locator).getText();
	}

}
