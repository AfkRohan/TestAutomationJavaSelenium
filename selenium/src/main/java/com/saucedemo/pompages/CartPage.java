package com.saucedemo.pompages;

import java.util.ArrayList;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage {

	@FindBy(xpath="//button[text()='Continue Shopping']")
	private WebElement buttonContinueShopping;
	
	@FindBy(xpath="//button[text()='Checkout']")
	private WebElement buttonCheckout;
	
	@FindBy(xpath="//div[@class='cart_quantity']")
	private ArrayList<WebElement> itemQuantities;
	
	@FindBy(xpath="//div[@class='cart_item_label']/a/div[@class='inventory_item_name']")
	private ArrayList<WebElement> itemNames;
	
	@FindBy(xpath="//div[@class='cart_item_label']/div[@class='inventory_item_desc']")
	private ArrayList<WebElement> itemDescriptions;
	
	@FindBy(xpath="//div[@class='cart_item_label']/div[@class='item_pricebar']/div[@class='inventory_item_price']")
	private ArrayList<WebElement> itemprices;
	
	@FindBy(xpath="//div[@class='cart_item_label']/div[@class='item_pricebar']/button")
	private ArrayList<WebElement> removeButton;

	public WebElement getButtonContinueShopping() {
		return buttonContinueShopping;
	}

	public WebElement getButtonCheckout() {
		return buttonCheckout;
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

	public ArrayList<WebElement> getRemoveButton() {
		return removeButton;
	}
	
}
