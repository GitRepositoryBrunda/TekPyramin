package com.comcast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsInformationPage {
	public ContactsInformationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createContactsButton;

	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Search.gif']")
	private WebElement searchicon;
	
	@FindBy(name = "submit")
	private WebElement searchButton;
	
	@FindBy(linkText="search_text")
	private WebElement searchTextField;

	public WebElement getCreateContactsButton() {
		return createContactsButton;
	}

	public WebElement getSearchicon() {
		return searchicon;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

	public WebElement getSearchTextField() {
		return searchTextField;
	}
	
}
