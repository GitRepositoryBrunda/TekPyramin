package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.ContactsInformationPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrganizationTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		//click on organizationlink
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// to click on addbutton
		OrganizationsInformationPage oip = new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();

		// to add orgname and save
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		String orgName=cnop.addOrgName(driver);
		cnop.getSavebtn().click();
		Thread.sleep(2000);

		// click on contactlnk
		hp.getContactlnk().click();
		ContactsInformationPage cip = new ContactsInformationPage(driver);
		cip.getCreateContactsButton().click();

		// contact creation page
		CreateNewContactPage cncp = new CreateNewContactPage(driver);
		cncp.addLastName(driver);
		String parentid = driver.getCurrentUrl();

		// opening child window
		cncp.getOrgLookup().click();
		Thread.sleep(3000);

		// switching to child window
		wUtil.switchWindow(driver, "Acounts");
		cncp.getContactSearchtf().click();
		cncp.getContactSearchtf().sendKeys(orgName);
		cncp.getContactSearchButton().click();
		
		// switching to parent window
		wUtil.switchWindow(driver, parentid);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		Thread.sleep(2000);
		
		//logout
		hp.Logout(driver);
		driver.close();

	}
}
