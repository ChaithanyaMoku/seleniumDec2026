package tests;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.HomePage;
import pages.LoginPage;
import pages.WelcomePage;
import static utils.CommonUtils.*;

import static utils.CommonUtils.*;

import static utils.CommonUtils.*;


public class SampleTestPage {

	@Test
	public void test() throws InterruptedException, IOException {
		reports = new ExtentReports("C:\\Users\\anush\\eclipse-workspace-1\\www.com.extentreportsconfiguration\\target\\executionreports.html");
		test = reports.startTest("demoblaze page");
		WebDriverManager.chromedriver().setup();
		ChromeOptions Opt = new ChromeOptions();
		driver = new ChromeDriver(Opt);
		test.log(LogStatus.INFO, "Driver Setup is Successful"+test.addScreenCapture(captureScreenshots("Homepage")));
		driver.manage().window().maximize();
	     driver.get("https://demoblaze.com/");
	     test.log(LogStatus.INFO, "Accessed the demoblaze page"+test.addBase64ScreenShot(captureScreenshots("demoblaze_page")));
	     HomePage homepage = new HomePage();
	     homepage.verifyLoginPage();
	     homepage.navigateToLoginPage();
	     new LoginPage().performLoginAction();
	     new WelcomePage().verifyWelcomePage();
	    driver.quit();
	    test.log(LogStatus.INFO, "browser closed");
	    reports.endTest(test);
	    reports.flush();
	    reports.close();
	}
	
}
