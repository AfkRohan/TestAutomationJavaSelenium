package selenium;

import java.io.IOException;
import java.util.NoSuchElementException;

import com.commonutilities.ExcelUtilities;
import com.commonutilities.PropertyUtilities;
import com.commonutilities.WebDriverUtlities;

public class Test2 {

	public static void main(String[] args) throws IOException {
		
		ExcelUtilities excel = new ExcelUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Checkout.xlsx");
		PropertyUtilities property = new PropertyUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Credentials.properties");
		
		// Scenario-2
		System.out.println("To Verify can remove products from the cart");
		
		WebDriverUtlities utility1 = new WebDriverUtlities(property.getBrowser(), property.getURL());
		utility1.login(property.getUsername(), property.getPassword());
		utility1.addBackPack();
		utility1.navigateToCart();
		utility1.removeItem();
		if(!utility1.checkCartIsEmpty()) {
			System.out.println("Test-Scenario 2 Failed");
		}
		else {
			System.out.println("Test-Scenario 2 Passed");
		}
		utility1.close();
	}

}
