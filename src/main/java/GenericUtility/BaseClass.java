package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.comcast.crm.objectrepositoryUtility.HomePage;
import com.comcast.crm.objectrepositoryUtility.LoginPage;
import com.crm.generic.webdriverutility.UtilityClassObject;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class BaseClass {

	public WebDriver driver;


	// @Parameters("BROWSER")
	@BeforeClass(groups = { "smoke", "regression" })
	public void launchBrowser(/* String BROWSER */) throws IOException {
		driver = new ChromeDriver();
		UtilityClassObject.setDriver(driver);
		driver=UtilityClassObject.getDriver();
		//WebDriver driver=UtilityClassObject.getDriver();
//		if (BROWSER.equals("chrome")) {
//			driver = new ChromeDriver();
//		} else if (BROWSER.equals("firefox")) {
//			driver = new FirefoxDriver();
//		} else {
//			driver = new ChromeDriver();
//		}
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.implicitylyWait(driver, 15);
		wUtil.LaunchBrowserWithUrl(driver);
	}

	@BeforeMethod(groups = { "smoke", "regression" })
	public void login() throws IOException {
		// login to application
		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys("admin");
		lp.getPassword().sendKeys("admin");
		lp.getLoginbtn().click();
	}

	@AfterMethod(groups = { "smoke", "regression" })
	public void logout() {
		HomePage hp = new HomePage(driver);
		hp.Logout(driver);
	}

	@AfterClass(groups = { "smoke", "regression" })
	public void closeBrowser() {
		driver.quit();
	}

}