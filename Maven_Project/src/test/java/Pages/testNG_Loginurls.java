package Pages;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;

public class testNG_Loginurls {
	  WebDriver driver;
	  By userName=By.id("idToken1");
		By userpwd=By.id("idToken2");
		public testNG_Loginurls(WebDriver driver) {
			this.driver=driver;
		}
  @Test
	  public void enterUName(String input) {
			driver.findElement(userName).sendKeys(input);
		}
		public void enterPWD(String input) {
			driver.findElement(userpwd).sendKeys(input);
		}

}
