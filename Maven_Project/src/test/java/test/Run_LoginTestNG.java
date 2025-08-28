package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pages.testNG_Loginurls;

public class Run_LoginTestNG {
  @Test
  public void Run_Login() {
	  WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://accounts.saucelabs.com/am/XUI/#login/");
		testNG_Loginurls login=new testNG_Loginurls(driver);
		login.enterUName("Raja");
		login.enterPWD("1243");
  }
}
