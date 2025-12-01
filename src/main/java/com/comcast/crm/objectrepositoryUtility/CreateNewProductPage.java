package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateNewProductPage {

	@FindBy(name="productname")
	private WebElement productNameTextField;
	
	@FindBy(xpath="//img[@src='themes/softed/images/select.gif']")
	private WebElement vendorNameLookup;
	
	public WebElement getVendorNameLookup() {
		return vendorNameLookup;
	}

	public WebElement getProductNameTextField() {
		return productNameTextField;
	}

	public void addProductName(WebDriver driver) throws EncryptedDocumentException, IOException {
		ExcelUtility eUtil=new ExcelUtility();
		JavaUtility jUtil=new JavaUtility();
		int ran=jUtil.generateRandomNumbers(1000);
		String productName=eUtil.getSingleDataFromExcelFile("Organization", 4, 6)+ran;
		productNameTextField.sendKeys(productName);

}
}
