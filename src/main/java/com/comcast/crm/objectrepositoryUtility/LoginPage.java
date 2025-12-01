package com.comcast.crm.objectrepositoryUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.fileutility.FileUtility;

public class LoginPage {
WebDriver driver;
public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(name="user_name")
private WebElement usernameedt;

@FindBy(name="user_password")
private WebElement passwordedt;

@FindBy(id="submitButton")
private WebElement loginbtn;

public WebDriver getDriver() {
	return driver;
}

public WebElement getUsername() {
	return usernameedt;
}

public WebElement getPassword() {
	return passwordedt;
}

public WebElement getLoginbtn() {
	return loginbtn;
}

//provide action
public void loginToapp(WebDriver driver) throws IOException {
driver.manage().window().maximize();
//to fetch data from properties file
FileUtility fUtil=new FileUtility();
String USERNAME=fUtil.getDataFromPropertiesFile("username");
String PASSWORD=fUtil.getDataFromPropertiesFile("password");
//to pass value in to text field
usernameedt.sendKeys(USERNAME);
passwordedt.sendKeys(PASSWORD);
loginbtn.click();
}}