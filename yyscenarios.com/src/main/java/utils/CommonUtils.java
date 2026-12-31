package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CommonUtils {
	
	public static WebDriver driver;
	
	public static String ScreenshotsMethod(String name) throws IOException {
		String path = System.getProperty("user.dir")+ "\\screenshots"+name+ ".jpg";
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(path));
		return path;
		
	}
	  

}
