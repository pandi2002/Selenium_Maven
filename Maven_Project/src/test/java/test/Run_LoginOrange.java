package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.LoginOrangeHrm;
public class Run_LoginOrange {
//	static WebDriver driver;
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LoginOrangeHrm login=new LoginOrangeHrm(driver);
		login.enterUName("Admin");
		login.enterPWD("admin123");
	}
}
