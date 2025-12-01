package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.UtilityClassObject;

import GenericUtility.BaseClass;

@Listeners(com.comcast.crm.generic.listnerUtility.ListnerImplementationClass.class)
public class OrganizationTest extends BaseClass {
	@Test(groups="regression")
	public void createOrgTest()throws IOException, InterruptedException {
		//click on organization button
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on orglink in homepage");
		
		
		//verify home page is displayed
//		String expectedTitle="Administrator";
//		String actualTitle=driver.getTitle();
//		Assert.assertTrue(expectedTitle.contains(actualTitle));
//		System.out.println("assertion pass");
		
		//to click on addbutton
		OrganizationsInformationPage oip=new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on createorg icon");
		
		//to add orgname and save
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);
		UtilityClassObject.getTest().log(Status.INFO, "added organization name");
		cnop.getSavebtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "new organization created");
		Thread.sleep(2000);
		}

	@Test(groups="regression")
	public void createOrgWithIndustryTest() throws IOException, InterruptedException {
		// click on organization button
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on organization link");

		// to click on addbutton
		OrganizationsInformationPage oip = new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on createorg icon");

		// to add orgname and save
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Orgname added");
		cnop.getIndustryDD().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on industry dropdown");
		
		//to select industry from dd based on index
		cnop.selectIndustryByIndex(driver, 3);
		UtilityClassObject.getTest().log(Status.INFO, "industry detail selected");
		cnop.selectTypeByIndex(driver, 4);
		UtilityClassObject.getTest().log(Status.INFO, "industry type selected");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		UtilityClassObject.getTest().log(Status.INFO, "created org with industry");
		Thread.sleep(2000);
	}

	@Test(groups="regression")
	public void createOrgWithPhoneTest() throws IOException, InterruptedException {
		//creating organization 
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on orglink");
		
		OrganizationsInformationPage oip=new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().submit();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on createorg icon");
		
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);
		UtilityClassObject.getTest().log(Status.INFO, "added orgname");
		
		//to add phone number
		cnop.addPhone(driver);
		UtilityClassObject.getTest().log(Status.INFO, "added phone detail");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		UtilityClassObject.getTest().log(Status.INFO, "org created with phone no");
		Thread.sleep(2000);
	}

}
