package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.ContactsInformationPage;
import com.comcast.crm.objectrepositoryUtility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithSupportDateTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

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
		
		//logout
		hp.Logout(driver);
		driver.close();
	}
}
