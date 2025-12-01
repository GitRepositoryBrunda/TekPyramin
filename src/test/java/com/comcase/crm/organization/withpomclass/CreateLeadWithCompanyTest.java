package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.CreateNewLeadsPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LeadInformationPage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateLeadWithCompanyTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		//login
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		//click on leadlink
		HomePage hp=new HomePage(driver);
		hp.getLeadslnk().click();
		LeadInformationPage lip=new LeadInformationPage(driver);
		lip.getCreateLeadIcon().click();
		
		//creating new lead with lname and company
		CreateNewLeadsPage cnlp=new CreateNewLeadsPage(driver);
		cnlp.addLastName(driver);
		cnlp.addCompany(driver);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
		Thread.sleep(2000);
		
		//logout
		hp.Logout(driver);
		driver.close();
	}
}