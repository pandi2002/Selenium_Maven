package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginOrangeHrm {
	WebDriver driver;
	By userName=By.name("username");
	By userpwd=By.name("password");
	public void enterUName(String input) {
		driver.findElement(userName).sendKeys(input);
	}
	public void enterPWD(String input) {
		driver.findElement(userpwd).sendKeys(input);
	}
	public LoginOrangeHrm(WebDriver driver) {
		this.driver=driver;
	}

}