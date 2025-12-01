package com.comcast.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Organizations")
	private WebElement orgLink;

	@FindBy(linkText = "Contacts")
	private WebElement contactlnk;

	@FindBy(linkText = "More")
	private WebElement morelnk;

	@FindBy(linkText = "Campaigns")
	private WebElement campaignslnk;
	
	@FindBy(linkText="Opportunities")
	private WebElement opportunitieslnk;

	@FindBy(linkText="Products")
	private WebElement productslnk;
	
	@FindBy(linkText="Reports")
	private WebElement reportslnk;
	
	@FindBy(linkText="Leads")
	private WebElement leadslnk;
	
	@FindBy(xpath= "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logouticon;
	
	@FindBy(xpath="//a[@href='index.php?module=Users&action=Logout']")
	private WebElement logoutlnk;
	
	@FindBy(name="Vendors")
	private WebElement vendorlnk;
	

	public WebElement getOrgLink() {
		return orgLink;
	}

	public WebElement getContactlnk() {
		return contactlnk;
	}

	public WebElement getMorelnk() {
		return morelnk;
	}

	public WebElement getCampaignslnk() {
		return campaignslnk;
	}

	public WebElement getOpportunitieslnk() {
		return opportunitieslnk;
	}

	public WebElement getProductslnk() {
		return productslnk;
	}

	public WebElement getReportslnk() {
		return reportslnk;
	}

	public WebElement getLeadslnk() {
		return leadslnk;
	}

	public WebElement getLogouticon() {
		return logouticon;
	}

	public WebElement getLogoutlnk() {
		return logoutlnk;
	}
	
	public void navigateToCampaignPage(WebDriver driver) {
		Actions action = new Actions(driver);
		action.moveToElement(morelnk).perform();
		campaignslnk.click();
	}
	
	public void navigateToVendorPage(WebDriver driver) {
		Actions action = new Actions(driver);
		action.moveToElement(morelnk).perform();
		vendorlnk.click();
	}	
	
	public void Logout(WebDriver driver) {
		Actions action=new Actions(driver);
		action.moveToElement(logouticon).perform();
		logoutlnk.click();
}
}
