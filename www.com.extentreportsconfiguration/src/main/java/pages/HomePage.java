package pages;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import static utils.CommonUtils.*;

import java.io.IOException;

import static utils.CommonUtils.*;

import static utils.CommonUtils.*;

public class HomePage {
	public By login_Btn = By.xpath("//*[@id='login2']");

	public void verifyLoginPage() throws IOException {
		 //verifyLoginPage
	     if(driver.getTitle().equals("STORE")) {
	    	test.log(LogStatus.PASS, "User is in Homepge"+test.addScreenCapture(captureScreenshots("Homepage")));
	    	 String titleOfThePage=driver.getTitle();
	    	
	     }
	    	 else {
	    			test.log(LogStatus.FAIL, "User not present in Homepage"+test.addScreenCapture("LoginFailed"));
	    	 }
		
	}

	public void navigateToLoginPage() throws IOException {
		 //navigateToLoginPage
	     driver.findElement(login_Btn).click();
	     test.log(LogStatus.INFO, "clicked on the login button in Homepage"+test.addScreenCapture(captureScreenshots("LoginTextBtn")));
		
	}
}
