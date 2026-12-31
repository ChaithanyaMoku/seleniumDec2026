package pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static utils.CommonUtils.*;

public class TablesVerification {
	
	public By Navigation_Menu = By.xpath("//ul[@id='navMenus']/li[4]");
	public By tableheader = By.xpath("//*[@class='table table-striped mt-3']/thead");
	public By tableRowNames = By.xpath("(//table[@class=\"table table-striped mt-3\"]/tbody/tr)");
			
	public void verifyTableContent() throws InterruptedException, IOException {
	  driver.findElement(Navigation_Menu).click();
	    Thread.sleep(3000);
	    String TableHeaders= driver.findElement(tableheader).getText();  
	   System.out.print(TableHeaders+" ");
	   Thread.sleep(3000);
	   ScreenshotsMethod("Tableofcontents");
	   List<WebElement> tableRows =driver.findElements(tableRowNames);
	   int rowCount= tableRows.size();
	// Print the number of Rows
	   System.out.println("number of Rows: "+ rowCount);
	   for(WebElement row:tableRows) {
		   String rowNames =row.getText();
		   System.out.println(rowNames);
	   }
	}

}
