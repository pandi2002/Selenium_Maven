package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginSauceLabs {
		WebDriver driver;
		By userName=By.id("idToken1");
		By userpwd=By.id("idToken2");
		public void enterUName(String input) {
			driver.findElement(userName).sendKeys(input);
		}
		public void enterPWD(String input) {
			driver.findElement(userpwd).sendKeys(input);
		}
		public LoginSauceLabs(WebDriver driver) {
			this.driver=driver;
		}
}
