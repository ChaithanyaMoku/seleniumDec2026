package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static utils.CommonUtils.*;

import java.io.IOException;

public class CheckBoxes {
	public By accordion_Btn = By.className("accordion-header");
	public By Nav_Menu= By.xpath("//ul[@id='navMenus']/li[2]");
	public By Checkboxele= By.xpath("//*[@id='c_bs_1']");
	
public void verifyCheckBoxes() throws IOException {
	driver.findElement(By.className("accordion-header")).click();
	driver.findElement(Nav_Menu).click();
	    WebElement checkbox = driver.findElement(Checkboxele);
	 
	    if(checkbox.isEnabled()) {
	    	checkbox.click();
	    	ScreenshotsMethod("Checkbox");
	    }}

}
