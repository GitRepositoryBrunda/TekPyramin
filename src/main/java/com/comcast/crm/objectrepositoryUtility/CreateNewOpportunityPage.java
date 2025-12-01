package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateNewOpportunityPage {
public CreateNewOpportunityPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
@FindBy(name="potentialname")
private WebElement opportunityNameTF;

@FindBy(xpath="//img[@src='themes/softed/images/select.gif']")
private WebElement organizationLookup;

@FindBy(name="search_text")
private WebElement organizationSearchTF;

@FindBy(xpath="//a[@href='javascript:window.close();']")
private WebElement organizationSearchButton;

public WebElement getOrganizationSearchTF() {
	return organizationSearchTF;
}

public WebElement getOrganizationSearchButton() {
	return organizationSearchButton;
}

public WebElement getOrganizationLookup() {
	return organizationLookup;
}

public String addOpportunityName(WebDriver driver) throws EncryptedDocumentException, IOException {
	ExcelUtility eUtil=new ExcelUtility();
	JavaUtility jUtil=new JavaUtility();
	int ran=jUtil.generateRandomNumbers(500);
	String oppname = eUtil.getSingleDataFromExcelFile("Organization", 1, 3) + ran;
	opportunityNameTF.sendKeys(oppname);
	return oppname;
	
}

public WebElement getOpportunityNameTF() {
	return opportunityNameTF;
}
}
