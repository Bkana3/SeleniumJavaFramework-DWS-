package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath = "//input[@value='Add to cart']")
	private WebElement AddToCart;
	
	@FindBy(id = "giftcard_2_RecipientName")
	private WebElement recipientName;
	
	@FindBy(id = "giftcard_2_RecipientEmail")
	private WebElement recipientEmail;
	
	@FindBy(id = "giftcard_2_Message")
	private WebElement message;
	
	@FindBy(id = "addtocart_2_EnteredQuantity")
	private WebElement Qty;
	
	@FindBy(id = "add-to-cart-button-2")
	private WebElement Addcart2;
	
	@FindBy(xpath = "//span[text()='Shopping cart']")
	private WebElement shoppingCart;
	
	@FindBy(className= "ico-logout")
	private WebElement logout;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void AddToCart() {
		AddToCart.click();
	}
	
	public void recipientName(String data) {
		recipientName.sendKeys(data);
	}
	
	public void recipientEmail(String data) {
		recipientEmail.sendKeys(data);
	}
	
	public void message(String data) {
		message.sendKeys(data);
	}
	
	public void Qty(String data) {
		Qty.sendKeys(data);
	}
	
	public void Addcart2() {
		Addcart2.click();
	}
	
	public void shoppingCart() {
		shoppingCart.click();
	}
	
	public void logout() {
		logout.click();
	}
	
	
}
