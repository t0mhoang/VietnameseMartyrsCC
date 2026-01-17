package pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import base.BasePage;

public class HomePage extends BasePage{
	
	private By homePageTitle = By.className("title");
	private By homeButton = By.xpath("//*[@id=\"root\"]/div[2]/header/div[1]/div/div/nav/ul/li[1]/a");
	
	
	public String getHomePageTitle() {
		return getText(homePageTitle);
	}
	
	public void verifyHomePage() {
		String actualTitle =getHomePageTitle();
		String expectedTitle = "Vietnamese Martyrs Catholic Church - Arlington, TX";
		Assert.assertEquals(actualTitle, expectedTitle, "Title Does NOT Match, Check Home Page Again");
	}

}
