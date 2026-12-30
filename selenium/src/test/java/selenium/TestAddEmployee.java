package selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.commonutilities.BaseClass;
import com.orangehrm.pompages.AddEmployeePage;
import com.orangehrm.pompages.DashboardPage;
import com.orangehrm.pompages.LoginPage;
import com.orangehrm.pompages.PimPage;

public class TestAddEmployee extends BaseClass {

	@Test
	public void AddEmployee() {
		// TODO Auto-generated method stub
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		 LoginPage lp = new LoginPage(driver);
		 lp.getUsername().sendKeys("Admin");
		 lp.getPassword().sendKeys("admin123");
		 lp.getLoginButton().click();
		 
		 DashboardPage dp = new DashboardPage(driver);
		 dp.getPim().click();
		 
		 PimPage pp = new PimPage(driver);
		 pp.getAddButton().click();
		 
		 AddEmployeePage ae = new AddEmployeePage(driver);
		 ae.getFirstName().sendKeys("Rob");
		 ae.getMiddleName().sendKeys("Van");
		 ae.getLastName().sendKeys("Dam");
		 ae.getSaveButton().click();

	}

}
