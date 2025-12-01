package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateNewLeadsPage {
public CreateNewLeadsPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

@FindBy(name="lastname")
private WebElement lnameTF;

@FindBy(id="phone")
private WebElement phoneTF;


@FindBy(name="company")
private WebElement companyTF;

public WebElement getCompanyTF() {
	return companyTF;
}

public WebElement getPhoneTF() {
	return phoneTF;
}

public WebElement getLnameTF() {
	return lnameTF;
}

public String addLastName(WebDriver driver) throws EncryptedDocumentException, IOException,NullPointerException {
	ExcelUtility eUtil = new ExcelUtility();
	JavaUtility jUtil = new JavaUtility();
	int ran = jUtil.generateRandomNumbers(1000);
	String elname = eUtil.getSingleDataFromExcelFile("Organization", 13, 3);
	String lname = elname + ran;
	lnameTF.click();
	lnameTF.sendKeys(lname);
	return lname;

}

public String addCompany(WebDriver driver) throws NullPointerException, EncryptedDocumentException, IOException{
ExcelUtility eUtil=new ExcelUtility();
JavaUtility jUtil=new JavaUtility();
int ran=jUtil.generateRandomNumbers(500);
String company= eUtil.getSingleDataFromExcelFile("Organization", 1, 5)+ran;
companyTF.sendKeys(company);
return company;
}
}