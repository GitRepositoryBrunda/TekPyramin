package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.comcast.crm.objectrepositoryUtility.OrganizationsInformationPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class createOrganizationTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		//launch browser
		WebDriver driver=new ChromeDriver();
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.implicitylyWait(driver, 15);
		wUtil.LaunchBrowserWithUrl(driver);
		
		//login to application
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(driver);
		
		//click on organization button
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//to click on addbutton
		OrganizationsInformationPage oip=new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();
		
		//to add orgname and save
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);
		cnop.getSavebtn().click();
		Thread.sleep(2000);
		hp.Logout(driver);
		driver.close();
		}
}
