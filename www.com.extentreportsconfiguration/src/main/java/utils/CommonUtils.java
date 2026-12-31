package utils;

import static utils.CommonUtils.driver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class CommonUtils {
	public static WebDriver driver;
    public static ExtentTest test;
    public static ExtentReports reports;
    
    public static String captureScreenshots(String name) throws IOException {
		String path = "C:\\Users\\anush\\eclipse-workspace-1\\www.com.extentreportsconfiguration\\target\\"+name+ ".png";
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileUtils.copyFile(src, new File(path));
	return path;
	}
}
