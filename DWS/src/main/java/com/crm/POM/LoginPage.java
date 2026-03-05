package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath= "//a[text()='Log in']")
	private WebElement login;
	
	@FindBy(id = "Email")
	private WebElement Email;
	
	@FindBy(id = "Password")
	private WebElement password;
	
	@FindBy(id = "RememberMe")
	private WebElement rememberMe;
	
	@FindBy(css = ".button-1.login-button")
	private WebElement login_butt;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void login() {
		login.click();
	}
	
	public void Email(String data) {
		Email.sendKeys(data);
	}
	
	public void password(String data) {
		password.sendKeys(data);
	}
	
	public void rememberMe() {
		rememberMe.click();
	}
	
	public void login_butt() {
		login_butt.click();
	}
}
