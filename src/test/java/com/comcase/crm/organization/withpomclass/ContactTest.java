package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryUtility.ContactsInformationPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.UtilityClassObject;
import com.crm.generic.webdriverutility.WebDriverUtility;

import GenericUtility.BaseClass;

@Listeners(com.comcast.crm.generic.listnerUtility.ListnerImplementationClass.class)
public class ContactTest extends BaseClass {
@Test(groups="smoke")
public void createContactTest() throws IOException {
	// click on contactlnk
	HomePage hp = new HomePage(driver);
	hp.getContactlnk().click();
	ContactsInformationPage cip = new ContactsInformationPage(driver);
	cip.getCreateContactsButton().click();

	// contact creation page
	CreateNewContactPage cncp = new CreateNewContactPage(driver);
	cncp.addLastName(driver);
	driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
}

@Test(groups="smoke")
public void createContactWithOrganizationTest() throws InterruptedException, IOException {
	//click on organizationlink
	WebDriverUtility wUtil=new WebDriverUtility();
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
	cncp.getContactSearchtf().sendKeys(orgName);
	cncp.getContactSearchButton().click();
	cncp.getSearchedElement().click();
	
	// switching to parent window
	wUtil.switchWindow(driver, parentid);
	UtilityClassObject.getDriver().findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	Thread.sleep(2000);
	}

@Test(groups="smoke")
public void createContactWithSupportDate() throws IOException {
	// click on contact link
	HomePage hp = new HomePage(driver);
	hp.getContactlnk().click();
	ContactsInformationPage cip = new ContactsInformationPage(driver);
	cip.getCreateContactsButton().click();

	// contact creation page with supportdate
	CreateNewContactPage cncp = new CreateNewContactPage(driver);
	String lname=cncp.addLastName(driver);
	cncp.getLastNameTF().sendKeys(lname);
	cncp.getSupportStartDate().clear();
	cncp.getSupportEndDate().clear();
	JavaUtility jUtil=new JavaUtility();
	String sdate = jUtil.getCalendarCurrentDate("YYYY-MM-dd");
	cncp.getSupportStartDate().sendKeys(sdate);
	String edate = jUtil.getCalendarRequiredDate("YYYY-MM-dd", 30);
	cncp.getSupportEndDate().sendKeys(edate);
	
	//save
	driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
	}
}
