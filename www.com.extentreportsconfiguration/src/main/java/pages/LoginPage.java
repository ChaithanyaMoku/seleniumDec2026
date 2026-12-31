package pages;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import static utils.CommonUtils.*;

import java.io.IOException;
public class LoginPage {
	public By userName = By.xpath("//*[@id=\"loginusername\"]");
	public By passWord = By.xpath("//*[@id=\"loginpassword\"]");
	public By loginpage_btn = By.xpath("//*[@onclick='logIn()']");
	public void performLoginAction() throws InterruptedException, IOException {
		//performLoginAction
		Thread.sleep(3000);
	     driver.findElement(userName).sendKeys("chitty");
	     driver.findElement(passWord).sendKeys("test@123");
	     Thread.sleep(3000);
	     driver.findElement(loginpage_btn).click();
	     test.log(LogStatus.INFO, "Clicked on the Login Button in the Login Page"+test.addScreenCapture(captureScreenshots("LoginPage")));
		
	}
}
