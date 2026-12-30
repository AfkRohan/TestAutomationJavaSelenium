package com.saucedemo.pompages;

import java.util.ArrayList;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class ProductsPage {
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	private WebElement CartLink;
	
	@FindBy(tagName="select")
	private WebElement sortFilter;
	
	@FindBy(xpath="//div[@class='inventory_item_label']/a/div[@class='inventory_item_name ']")
	private ArrayList<WebElement> productNames;
	
	@FindBy(xpath="//div[@class='inventory_item_label']/div[@class='inventory_item_desc']")
	private ArrayList<WebElement> productDescriptions;
	
	@FindBy(xpath="//div[@class='pricebar']/div[@class='inventory_item_price']")
	private ArrayList<WebElement> productPrices;
	
	@FindBy(xpath="//div[@class='pricebar']/button[text()= 'Add to cart']")
	private ArrayList<WebElement> addToCartButtons;
	
	@FindBy(xpath="//div[@class='pricebar']/button[text()= 'Remove']")
	private ArrayList<WebElement> removeButton;

	public WebElement getCartLink() {
		return CartLink;
	}

	public WebElement getSortFilter() {
		return sortFilter;
	}

	public ArrayList<WebElement> getProductNames() {
		return productNames;
	}

	public ArrayList<WebElement> getProductDescriptions() {
		return productDescriptions;
	}

	public ArrayList<WebElement> getProductPrices() {
		return productPrices;
	}

	public ArrayList<WebElement> getAddToCartButtons() {
		return addToCartButtons;
	}

	public ArrayList<WebElement> getRemoveButton() {
		return removeButton;
	}

}
