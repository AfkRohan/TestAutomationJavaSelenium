package selenium;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.commonutilities.ExcelUtilities;
import com.commonutilities.PropertyUtilities;
import com.commonutilities.WebDriverUtlities;

public class Test3 {

	public static void main(String[] args) throws IOException {
		

		ExcelUtilities excel = new ExcelUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Checkout.xlsx");
		PropertyUtilities property = new PropertyUtilities("C:\\Users\\r_o_h\\OneDrive\\Desktop\\Qspiders\\advanced selenium\\selenium\\src\\main\\resources\\Credentials.properties");
		
		// Scenario-3
		
		System.out.println("To Verify that a user can sort products");
		
		WebDriverUtlities utility11 = new WebDriverUtlities(property.getBrowser(), property.getURL());
		utility11.login(property.getUsername(), property.getPassword());
		utility11.sortProductsAlphabetically();
		List<WebElement> products= utility11.getProducts();
		ArrayList<String> productNames = new ArrayList<String>();
		for(WebElement product : products) {
			productNames.addLast(product.getText());
		}
		boolean isSorted=true;
		for(int i=0; i < productNames.size()-1; i++) {
			if(String.CASE_INSENSITIVE_ORDER.compare(productNames.get(i), productNames.get(i+1)) > 0) {
				isSorted=false;
			}
		}
		utility11.close();
		
		if(isSorted) {
			System.out.println("The products are sorted");
		}
		else {
			System.out.println("The products are not sorted");
		}
	}

}
