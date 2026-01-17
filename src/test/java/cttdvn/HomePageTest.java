package cttdvn;

import org.testng.annotations.Test;

import testbase.BaseTest;

public class HomePageTest extends BaseTest {
	
	@Test
	public void openHomePage() {
		homePage.verifyHomePage();
	}

}
