package com.orangehrm.pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {

	@FindBy(xpath="//button[text()=' Add ']")
	private WebElement addButton;
	
	public PimPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddButton() {
		return addButton;
	}
	
	
	
}
