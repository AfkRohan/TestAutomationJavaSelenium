package testNGpractice.pkg2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ProgramTest1 {
	
	@Test(groups = "regression")
	public void demoTest1() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.youtube.com/");
		Reporter.log("Navigated to Youtube successfully", true);
	}
	
	@Test(groups = "regression")
	public void demoTest2() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.com/");
		Reporter.log("Navigated to Amazon.com successfully", true);
	}
	
	@Test(groups = "regression")
	public void demoTest3() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com/");
		Reporter.log("Navigated to Instagram successfully", true);
	}

}
