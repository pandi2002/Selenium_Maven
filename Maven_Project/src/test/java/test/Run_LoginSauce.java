package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.LoginSauceLabs;

public class Run_LoginSauce {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://accounts.saucelabs.com/am/XUI/#login/");
		LoginSauceLabs login=new LoginSauceLabs(driver);
		login.enterUName("Raja");
		login.enterPWD("1243");
	}

}
