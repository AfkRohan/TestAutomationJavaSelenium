package selenium;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebElement;

import com.commonutilities.ExcelUtilities;
import com.commonutilities.PropertyUtilities;
import com.commonutilities.WebDriverUtlities;

public class Test1 {

	public static void main(String[] args) throws IOException {
		
		ExcelUtilities excel = new ExcelUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Checkout.xlsx");
		PropertyUtilities property = new PropertyUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Credentials.properties");
		
		// Scenario-1
		System.out.println("To Verify Bagpack is getting added to cart successfully");
		
		WebDriverUtlities utility = new WebDriverUtlities(property.getBrowser(), property.getURL());
		utility.login(property.getUsername(), property.getPassword());
		utility.addBackPack();
		utility.navigateToCart();
		if((utility.getProductNameFromCart()).equals("Sauce Labs Backpack")) {
			System.out.println("Test-Scenario 1 Passed");
		}
		utility.close();
	}
}

