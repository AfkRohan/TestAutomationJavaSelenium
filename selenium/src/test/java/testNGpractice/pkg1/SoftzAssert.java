package testNGpractice.pkg1;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftzAssert {

	@Test
	public void mainTest() {
		// TODO Auto-generated method stub

		String expected_result = "Result";
		String actual_result = "Result";
		Reporter.log("Step1", true);
		Reporter.log("Step2", true);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(expected_result, actual_result);
		Reporter.log("Step3", true);
		soft.assertAll();
	}

}
