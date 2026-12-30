package testNGpractice.pkg1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ProgramTest1 {
	
	@Test(groups = "smoke")
	public void demoTest1() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		Reporter.log("Navigated to Facebook.com successfully", true);
	}
	
	@Test(groups = "regression")
	public void demoTest2() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		Reporter.log("Navigated to Myntra.com successfully", true);
	}
	
	@Test(groups = "smoke")
	public void demoTest3() {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com/");
		Reporter.log("Navigated to Flipkart successfully", true);
	}

}
