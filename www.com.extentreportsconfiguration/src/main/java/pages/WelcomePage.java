package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.relevantcodes.extentreports.LogStatus;

import static utils.CommonUtils.*;

import java.io.IOException;
public class WelcomePage {
	public By logout_btn = By.xpath("//*[@id=\"logout2\"]");
	public By lgnusername =By.xpath("//*[@id=\"nameofuser\"]");
	public void verifyWelcomePage() throws InterruptedException, IOException {
		 //verifyWelcomePage
	     Thread.sleep(4000);
	     WebElement userName = driver.findElement(logout_btn);
	     if(userName.isDisplayed()) {
	    test.log(LogStatus.PASS, "User logined to the page as Expected"+ "nameOfTheUser:"+ driver.findElement(lgnusername).getText()+test.addScreenCapture(captureScreenshots("userlogined_ss")));
	     }
	     else {
	    	test.log(LogStatus.FAIL, "LoginAction Failed"+test.addScreenCapture(captureScreenshots("LoginFailed_ss")));
	     }
		
	}

}
