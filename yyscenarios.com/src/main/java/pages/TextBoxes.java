package pages;

import org.openqa.selenium.By;
import static utils.CommonUtils.*;

import java.io.IOException;

public class TextBoxes {
	
	public By Name = By.id("fullname");
	public By Mail = By.xpath("//input[@id='email']");
	public By Address = By.xpath("//textarea[@name='address']");		
	public By Password = By.xpath("//*[@type='password']");
	public By Submit_Btn = By.xpath("//*[@type='submit']");
			
	public void textMethods() throws InterruptedException, IOException {
	driver.findElement(Name).sendKeys("Chaithu");
	Thread.sleep(3000);
	ScreenshotsMethod("Textbox");
	driver.findElement(Mail).sendKeys("chaithu@gmail.com");
	driver.findElement(Address).sendKeys("Ayyappa nagar,park road");
	driver.findElement(Password).sendKeys("password@123");
driver.findElement(Submit_Btn).click();
Thread.sleep(3000);
	}

}
