package com.saucedemo.pompages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage {

	@FindBy(xpath="//input[@placeholder='First Name']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@placeholder='Last Name']")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@placeholder='Zip/Postal Code']")
	private WebElement zipCode;
	
	@FindBy(xpath="//button[text()='Continue Shopping']")
	private WebElement buttonContinueShopping;
	
	@FindBy(xpath="//button[text()='Checkout']")
	private WebElement buttonCheckout;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getZipCode() {
		return zipCode;
	}

	public WebElement getButtonContinueShopping() {
		return buttonContinueShopping;
	}

	public WebElement getButtonCheckout() {
		return buttonCheckout;
	}
	
	
}
