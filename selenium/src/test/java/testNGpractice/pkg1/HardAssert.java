package testNGpractice.pkg1;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssert {

	@Test
	public void mainTest() {
		// TODO Auto-generated method stub

		String expected_result = "Result";
		String actual_result = "Resul";
		Reporter.log("Step1", true);
		Reporter.log("Step2", true);
		Assert.assertEquals(expected_result, actual_result);
		Reporter.log("Step3", true);

	}

}
