package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.CreateNewOpportunityPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.comcast.crm.objectrepositoryUtility.OpportunityInformationPage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOpportunitiesWithOrganizationTest {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		// click on organizationlink
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// to click on addbutton
		OrganizationsInformationPage oip = new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();

		// to add orgname and save
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		String orgName = cnop.addOrgName(driver);
		cnop.getSavebtn().click();
		Thread.sleep(2000);

		// opening opportunities module and adding mandatory field
		hp.getOpportunitieslnk().click();
		OpportunityInformationPage orip=new OpportunityInformationPage(driver);
		orip.getCreateOpportunitiesicon().click();

		CreateNewOpportunityPage cnopp=new CreateNewOpportunityPage(driver);
		cnopp.addOpportunityName(driver);
		String parentid = driver.getCurrentUrl();

		// opening organization lookup
		cnopp.getOrganizationLookup().click();
		
		// handling windows
		wUtil.switchWindow(driver, "Accounts&action");
		cnopp.getOrganizationSearchTF().sendKeys(orgName);
		cnopp.getOrganizationSearchButton().click();
		
		// logout
		wUtil.switchWindow(driver, parentid);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		hp.Logout(driver);
		driver.close();
	}
}
