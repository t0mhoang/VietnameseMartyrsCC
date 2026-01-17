package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits extends Utility{
	
//	private final WebDriver driver = DriverManager.getDriver();//This variable N Utility.getUtilityDriver R interchangable
	private final WebDriverWait wait = new WebDriverWait(getUtilityDriver(), Duration.ofSeconds(10));
	
	public void waitForVisibility(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitForClickable(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

}
