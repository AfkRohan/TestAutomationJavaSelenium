package com.commonutilities;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.ITestListener;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.orangehrm.pompages.LoginPage;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	protected ExcelUtilities excel; 
    protected PropertyUtilities property;
    protected WebDriver driver;
    
    @BeforeSuite
    public void BeforeSuite() {
    	Reporter.log("Database Connected", true);
    }
	
    @Parameters("BROWSER")
	@BeforeClass
	public void BSConfig(String browser) throws IOException {
	String Browser = browser;
		
		property = new PropertyUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Credentials.properties");
		
		if(Browser.toLowerCase().equals("firefox")) {
			 this.driver = new FirefoxDriver();
		 }
		 else if(Browser.toLowerCase().equals("chrome")) {
			 this.driver = new ChromeDriver();
		 }
		 else if(Browser.toLowerCase().equals("edge")) {
			 this.driver = new EdgeDriver();
		 }
		 else {
			 this.driver = new SafariDriver();
		 }
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@org.testng.annotations.BeforeMethod
	public void BeforeMethod() {
		String URL = property.getURL();
		String USERNAME = property.getUsername();
		String PASSWORD = property.getPassword();
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LoginPage login = new LoginPage(driver);
		login.getUsername().sendKeys(USERNAME);
		login.getPassword().sendKeys(PASSWORD);
		login.getLoginButton().click();
	}
	
	@org.testng.annotations.AfterMethod
	public void AfterMethod() {
		Reporter.log("After Method");
	}
	
	@AfterClass
	public void ASAction() {
		driver.quit();
	}
	
	@AfterSuite
	public void AfterSuite() {
		Reporter.log("The Database Connectivity close", true);
	}
	
}
