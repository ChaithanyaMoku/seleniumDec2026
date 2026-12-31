package www.practicesession1;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.google.common.collect.Tables;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CheckBoxes;
import pages.TablesVerification;
import pages.TextBoxes;
import utils.CommonUtils;
import static utils.CommonUtils.*;

public class PracticeOne {
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
         driver= new ChromeDriver();
		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		 new TextBoxes().textMethods();
	      CheckBoxes checkboxes = new CheckBoxes();
	      checkboxes.verifyCheckBoxes();
	    new TablesVerification().verifyTableContent();
	        driver.quit();
}}