package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateorganizationWithIndustryTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);
		// login to vtiger
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		// click on organization button
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// to click on addbutton
		OrganizationsInformationPage oip = new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();

		// to add orgname and save
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);

		// create organization
		CreateNewOrganizationPage cno=new CreateNewOrganizationPage(driver);
		cno.addOrgName(driver);
		cno.getIndustryDD().click();
		
		//to select industry from dd based on index
		cnop.selectIndustryByIndex(driver, 3);
		cnop.selectTypeByIndex(driver, 4);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		Thread.sleep(2000);
		//logout
		hp.Logout(driver);
	}
}
