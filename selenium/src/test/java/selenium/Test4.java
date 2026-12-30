package selenium;

import java.io.IOException;
import java.util.HashMap;

import com.commonutilities.ExcelUtilities;
import com.commonutilities.PropertyUtilities;
import com.commonutilities.WebDriverUtlities;

public class Test4 {

	public static void main(String[] args) throws IOException {
		

		ExcelUtilities excel = new ExcelUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Checkout.xlsx");
		PropertyUtilities property = new PropertyUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Credentials.properties");
		
		// Scenario-4

		System.out.println("Checkout Test");
		WebDriverUtlities utility2 = new WebDriverUtlities(property.getBrowser(), property.getURL());
		utility2.login(property.getUsername(), property.getPassword());
		utility2.addBackPack();
		utility2.navigateToCart();
		utility2.checkOut();
		utility2.fillCheckOutForm(excel.getValue(0, 0, "Sheet1"), excel.getValue(0, 1, "Sheet1"), excel.getValue(0, 2, "Sheet1"));
		HashMap<String, String> hm = utility2.fetchTheFormSubmission();
		if(hm.get("name").equals("Sauce Labs Backpack") && hm.get("price").equals("$29.99") && hm.get("quantity").equals("1")) {
			System.out.println("Checkout data verified successfully!");
		}
		else {
			System.out.println("Checkout data not verified");
		}
		utility2.close();
	}

}
