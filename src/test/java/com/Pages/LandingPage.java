package com.Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {

	@FindBy(linkText = "Login") WebElement linkLogin;
	@FindBy(linkText = "Register") WebElement linkRegister;
	@FindBy(xpath = "//input[@name='search[keywords]']") WebElement txtSearchbox;
	@FindBy(xpath = "//button[@value='Search']") WebElement btnSearch;
	@FindBy(linkText = "Advanced Search") WebElement linkAdvanceSearch;
	@FindBy(xpath = "//li[text()='No products found.']") WebElement noProductFound;
	

	public LandingPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public boolean isEmailDisplayed() {
	return 	linkLogin.isDisplayed();
	}

	public void isEmailClickable() {
	 	linkLogin.click();
	}
	public boolean isRegisterDisplayed() {
		return 	linkRegister.isDisplayed();
	}
	
	public void isRegisterClickable() {
		linkRegister.click();
	}
	
	public void searchBox(String text)
	{
		txtSearchbox.sendKeys(text);
	}
	
	public void clickSearch()
	{
		btnSearch.click();
	}
	public boolean isAdvanceSearchDisplayed()
	{
		return linkAdvanceSearch.isDisplayed();
	}
	public void isAdvanceSearchClickable()
	{
		 linkAdvanceSearch.click();
	}

	public String NoProduct()
	{
		return noProductFound.getText();
	}
}
