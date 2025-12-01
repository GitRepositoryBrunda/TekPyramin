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

public class CreateOranganizatioWirhPhoneTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		//launch browser
		WebDriver driver=new ChromeDriver();
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(driver);
		
		//creating organization 
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationsInformationPage oip=new OrganizationsInformationPage(driver);
		oip.getCreateOrganizationicon().click();
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.addOrgName(driver);
		
		//to add phone number
		cnop.addPhone(driver);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		hp.Logout(driver);
}
}
