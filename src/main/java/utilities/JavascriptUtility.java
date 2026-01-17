package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavascriptUtility extends Utility {
	
	
	public static void ScrollToElementJS(By locator) {
		WebElement element = getUtilityDriver().findElement(locator);
		((JavascriptExecutor)getUtilityDriver()).executeScript("arguments[0].scrollIntoView();", element);
	}

}
