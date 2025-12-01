package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateNewOrganizationPage {
	public CreateNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	@FindBy(xpath="//input[@title='Cancel [Alt+X]']")
	private WebElement cancelbtn;
	
	@FindBy(name="accountname")
	private WebElement orgnameTextField;

	@FindBy(name="industry")
	private WebElement industryDD;
	
	@FindBy(name="accounttype")
	private WebElement typeDD;
	
	@FindBy(id="phone")
	private WebElement phoneTextField;
	
	@FindBy(name="search")
	private WebElement contactSearchButton;
	
	public WebElement getContactSearchButton() {
		return contactSearchButton;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}

	public WebElement getOrgnameTextField() {
		return orgnameTextField;
	}
	
	public WebElement getTypeDD() {
		return typeDD;
	}
	
	//adding actions:sending orgname in to orgtextfield
	public String addOrgName(WebDriver driver) throws EncryptedDocumentException, IOException {
	ExcelUtility eUtil = new ExcelUtility();
	JavaUtility jUtil = new JavaUtility();
	int ran = jUtil.generateRandomNumbers(1000);
	String orgname = eUtil.getSingleDataFromExcelFile("Organization", 1, 3)+ran;
	orgnameTextField.sendKeys(orgname);
	return orgname;
	}
	
	public void addPhone(WebDriver driver) throws EncryptedDocumentException, IOException {
		ExcelUtility eUtil = new ExcelUtility();
		String phone = eUtil.getSingleDataFromExcelFile("Organization", 7, 2);
		phoneTextField.sendKeys(phone);
		}
	
	public void selectIndustryByIndex(WebDriver driver,int index) {
	Select sel=new Select(getIndustryDD());
	sel.selectByIndex(index);
	}
	
	public void selectTypeByIndex(WebDriver driver,int index) {
		Select sel=new Select(getIndustryDD());
		sel.selectByIndex(index);
		}

	
}