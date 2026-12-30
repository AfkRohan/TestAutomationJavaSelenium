package com.commonutilities;

import java.util.HashMap;
import java.util.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtlities {
	 
	WebDriver driver;
	 
	 public WebDriverUtlities(String browser, String URL){
		 if(browser.toLowerCase().equals("firefox")) {
			 this.driver = new FirefoxDriver();
		 }
		 else if(browser.toLowerCase().equals("chrome")) {
			 this.driver = new ChromeDriver();
		 }
		 else if(browser.toLowerCase().equals("edge")) {
			 this.driver = new EdgeDriver();
		 }
		 else {
			 this.driver = new SafariDriver();
		 }
		 driver.navigate().to(URL);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 }
	 
	 public void login(String username, String password) {
		 this.driver.findElement(By.xpath("//input[1]")).sendKeys(username);
		 this.driver.findElement(By.xpath("(//input)[2]")).sendKeys(password);
		 this.driver.findElement(By.xpath("(//input)[3]")).click();
	}
	 
	 public void addBackPack() {
		 this.driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
	 }
	 
	 public void navigateToCart() {
		 this.driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	 }
	 
	 public String getProductNameFromCart() {
		 return this.driver.findElement(By.xpath("//div[@class='cart_list']//div[text()='Sauce Labs Backpack']")).getText();
	 }
	 
	 public boolean checkCartIsEmpty() {
		
		List<WebElement> elements=this.driver.findElements(By.xpath("//div[@class='cart_list']//div[text()='Sauce Labs Backpack']"));
		 if(elements.size()==0) {
			 return true;
		 }
		 return false;
		 
	 }
	 
	 public void removeItem() {
		 this.driver.findElement(By.xpath("//div[@class='cart_list']//button[text()='Remove']")).click();
	 }
	 
	 public void navigateToProductsPage() {
		 this.driver.navigate().to("https://www.saucedemo.com/inventory.html");
	 }
	 
	 public void sortProductsAlphabetically() {
		Select filter = new Select(this.driver.findElement(By.xpath("//select")));
		filter.selectByContainsVisibleText("A to Z");
	 }
	 
	 public List<WebElement> getProducts(){
		 return driver.findElements(By.xpath("//div[@class='inventory_item']/div[@class='inventory_item_description']/div[@class='inventory_item_label']/a"));
	 }
	 
	 public void checkOut() {
		 this.driver.findElement(By.xpath("//button[@id='checkout']")).click();
	 }
	 
	 public void fillCheckOutForm(String fname, String lname, String postalCode) {
		 this.driver.findElement(By.xpath("(//input)[1]")).sendKeys(fname);
		 this.driver.findElement(By.xpath("(//input)[2]")).sendKeys(lname);
		 this.driver.findElement(By.xpath("(//input)[3]")).sendKeys(postalCode);
		 this.driver.findElement(By.xpath("//input[@value='Continue']")).click();
	 }
	 
	 public HashMap<String,String> fetchTheFormSubmission() {
		 String quantity = this.driver.findElement(By.xpath("//div[@class='cart_quantity']")).getText();
		 String price = this.driver.findElement(By.xpath("//div[@class='inventory_item_price']")).getText();
		 String name = this.driver.findElement(By.xpath("//div[@class='cart_item_label']/a")).getText();
		 HashMap<String, String> hm = new HashMap<String,String>();
		 hm.put("price", price);
		 hm.put("quantity", quantity);
		 hm.put("name", name);
		 return hm;
	 }
	 
	 public void close() {
		 this.driver.quit();
	 }
	 
	 
}
