package com.crm.generic.webdriverutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void BrowserLaunch(WebDriver driver) throws IOException {
		FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\login.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER = pobj.getProperty("browser");
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
	}

	public void LaunchBrowserWithUrl(WebDriver driver) throws IOException {
		FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\login.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String URL = pobj.getProperty("url");
		driver.get(URL);
	}

	public void explicitlyWait(WebDriver driver, String url) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.urlToBe(url));
	}

	public void implicitylyWait(WebDriver driver, int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void minimizeBrowser(WebDriver driver) {
		driver.manage().window().minimize();
	}

	public void mouseHoveringAction(WebDriver driver, WebElement targetEle) {
		Actions act = new Actions(driver);
		act.moveToElement(targetEle).perform();
	}

	/**
	 * This is a generic method to select dropdown option using index
	 * 
	 * @param dropdownEle
	 * @param index
	 */
	public void selectOptionByIndex(WebDriver driver,WebElement dropdownEle, int index) {
		Select sel = new Select(dropdownEle);
		sel.selectByIndex(index);
	}

	/**
	 * This is a generic method to select dropdown option using value
	 * 
	 * @param dropdownEle
	 * @param valueAttribute
	 */
	public void selectOptionByValue(WebDriver driver,WebElement dropdownEle, String valueAttribute) {
		Select sel = new Select(dropdownEle);
		sel.selectByValue(valueAttribute);
	}

	/**
	 * This is a generic method to select dropdown option using visibletext
	 * 
	 * @param dropdownEle
	 * @param visibleText
	 */
	public void selectOptionByVisibleText(WebDriver driver,WebElement dropdownEle, String visibleText) {
		Select sel = new Select(dropdownEle);
		sel.selectByVisibleText(visibleText);
	}

	public void switchWindow(WebDriver driver, String expectedUrl) {
		Set<String> windowIds = UtilityClassObject.getDriver().getWindowHandles();
		//System.out.println("s:"+windowIds.size());
		for (String wId : windowIds) {
			UtilityClassObject.getDriver().switchTo().window(wId);
			String actualUrl=driver.getCurrentUrl();
			if (actualUrl.contains(expectedUrl))
				break;
		}
	}
}
