package test;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pages.Login_fromPropertyfile;
public class Run_PropertyFile {
	@Test
	public void Run_property() throws IOException {
		FileReader fr=new FileReader("C:\\Users\\rajapandi.p\\Documents\\Maven_Project\\Maven_Project\\Utility\\credentials.properties");
		Properties pro=new Properties();
		pro.load(fr);
		WebDriver driver=new ChromeDriver();
		driver.get(pro.getProperty("urls"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Login_fromPropertyfile login=new Login_fromPropertyfile(driver);
		login.enterUName(pro.getProperty("uname"));
		login.enterUpass(pro.getProperty("upass"));
	}
}
