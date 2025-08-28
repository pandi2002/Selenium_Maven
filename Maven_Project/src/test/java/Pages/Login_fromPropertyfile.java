package Pages;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login_fromPropertyfile {
	WebDriver driver;
	By userName=By.id("idToken1");
	By userpwd=By.id("idToken2");
	
	@Test
	public void enterUName(String input) {
		driver.findElement(userName).sendKeys(input);

	}
	public void enterUpass(String input) {
		driver.findElement(userpwd).sendKeys(input);

	}
	public Login_fromPropertyfile(WebDriver driver) {
		this.driver=driver;
	}
}
