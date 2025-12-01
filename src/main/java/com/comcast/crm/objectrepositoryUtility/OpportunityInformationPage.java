package com.comcast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunityInformationPage {

	public OpportunityInformationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
private WebElement createOpportunitiesicon;

@FindBy(xpath="//img[@src='themes/softed/images/btnL3Search.gif']")
private WebElement searchicon;

@FindBy(linkText="search_text")
private WebElement searchTextField;

@FindBy(name = "submit")
private WebElement searchButton;

public WebElement getCreateOpportunitiesicon() {
	return createOpportunitiesicon;
}

public WebElement getSearchicon() {
	return searchicon;
}

public WebElement getSearchTextField() {
	return searchTextField;
}

public WebElement getSearchButton() {
	return searchButton;
}

}
