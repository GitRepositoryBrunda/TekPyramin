package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateNewContactPage {
	public CreateNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "lastname")
	private WebElement lastNameTF;

	@FindBy(xpath = "//input[@name='account_id']//following-sibling::img")
	private WebElement orgLookup;

	@FindBy(name = "search_text")
	private WebElement contactSearchtf;

	@FindBy(name = "search")
	private WebElement contactSearchButton;

	@FindBy(name = "support_start_date")
	private WebElement supportStartDate;

	@FindBy(name = "support_end_date")
	private WebElement supportEndDate;

	@FindBy(xpath = "//a[@href='javascript:window.close();']")
	private WebElement searchedElement;
	

	public WebElement getSearchedElement() {
		return searchedElement;
	}

	public WebElement getSupportStartDate() {
		return supportStartDate;
	}

	public WebElement getSupportEndDate() {
		return supportEndDate;
	}

	public WebElement getContactSearchButton() {
		return contactSearchButton;
	}

	public WebElement getContactSearchtf() {
		return contactSearchtf;
	}

	public WebElement getOrgLookup() {
		return orgLookup;
	}

	public WebElement getLastNameTF() {
		return lastNameTF;
	}

	public String addLastName(WebDriver driver) throws EncryptedDocumentException, IOException, NullPointerException {
		ExcelUtility eUtil = new ExcelUtility();
		JavaUtility jUtil = new JavaUtility();
		int ran = jUtil.generateRandomNumbers(1000);
		String elname = eUtil.getSingleDataFromExcelFile("Organization", 13, 3);
		String lname = elname + ran;
		WebElement lNameTF = driver.findElement(By.name("lastname"));
		lNameTF.click();
		lNameTF.sendKeys(lname);
		return lname;

	}

}