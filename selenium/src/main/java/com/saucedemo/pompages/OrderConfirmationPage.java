package com.saucedemo.pompages;

import java.util.ArrayList;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderConfirmationPage {

	@FindBy(xpath="//button[text()='Cancel']")
	private WebElement buttonCancel;
	
	@FindBy(xpath="//button[text()='Finish']")
	private WebElement buttonFinish;
	
	@FindBy(xpath="//div[@class='cart_quantity']")
	private ArrayList<WebElement> itemQuantities;
	
	@FindBy(xpath="//div[@class='cart_item_label']/a/div[@class='inventory_item_name']")
	private ArrayList<WebElement> itemNames;
	
	@FindBy(xpath="//div[@class='cart_item_label']/div[@class='inventory_item_desc']")
	private ArrayList<WebElement> itemDescriptions;
	
	@FindBy(xpath="//div[@class='cart_item_label']/div[@class='item_pricebar']/div[@class='inventory_item_price']")
	private ArrayList<WebElement> itemprices;

	public WebElement getButtonCancel() {
		return buttonCancel;
	}

	public WebElement getButtonFinish() {
		return buttonFinish;
	}

	public ArrayList<WebElement> getItemQuantities() {
		return itemQuantities;
	}

	public ArrayList<WebElement> getItemNames() {
		return itemNames;
	}

	public ArrayList<WebElement> getItemDescriptions() {
		return itemDescriptions;
	}

	public ArrayList<WebElement> getItemprices() {
		return itemprices;
	}
	
}
