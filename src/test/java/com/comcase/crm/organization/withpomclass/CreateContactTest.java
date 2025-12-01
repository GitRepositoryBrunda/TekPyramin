package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.ContactsInformationPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactTest {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		// click on contactlnk
		HomePage hp = new HomePage(driver);
		hp.getContactlnk().click();
		ContactsInformationPage cip = new ContactsInformationPage(driver);
		cip.getCreateContactsButton().click();

		// contact creation page
		CreateNewContactPage cncp = new CreateNewContactPage(driver);
		cncp.addLastName(driver);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();

		// logout
		hp.Logout(driver);
	}
}
