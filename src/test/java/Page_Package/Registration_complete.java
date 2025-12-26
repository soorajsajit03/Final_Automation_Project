package Page_Package;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.PageFactory;

public class Registration_complete {
	
	
	WebDriver driver;
	
	public Registration_complete(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void proof() throws IOException, InterruptedException {
		
		Thread.sleep(2000);
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./screenshot/RTS_final.png"));
		
		System.out.println("The sccreenshot saved successfully");
		
	}
	

}
