package com.comcast.crm.generic.listnerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.generic.webdriverutility.UtilityClassObject;

public class ListnerImplementationClass implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		// configuration
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_" + time + ".html");
		spark.config().setDocumentTitle("CRM suite result");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.STANDARD);

		// add env info and create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("browser", "chrome");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		System.out.println("=======" + testName + "==========Fail=====");
		TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.getDriver();
		String filePath = ts.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(filePath, testName + "_" + time);
		test.log(Status.FAIL, "=========" + testName + "=====fail=======");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("=====" + result.getMethod().getMethodName() + "=========start=====");
		ExtentTest test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "=========" + result.getMethod().getMethodName() + "=====Started=======");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("===========" + result.getMethod().getMethodName() + "========pass======");
		test.log(Status.PASS, "=========" + result.getMethod().getMethodName() + "=====pass=======");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}
}
