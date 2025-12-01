package com.comcase.crm.organization.withpomclass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CheckReportsTest {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		// launch browser
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.LaunchBrowserWithUrl(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(driver);

		// more link
		HomePage hp = new HomePage(driver);
		hp.getMorelnk();
		wUtil.mouseHoveringAction(driver, hp.getReportslnk());
		hp.getReportslnk().click();

		// logout
		hp.Logout(driver);
	}
}