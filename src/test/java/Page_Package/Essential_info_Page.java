package Page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Essential_info_Page {
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[1]/div[2]/div[1]/div/select")WebElement loc;
	
	
	
public  Essential_info_Page(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}



	public void location() throws InterruptedException {
		
		Select ob=new Select(loc);
		ob.selectByVisibleText("National");
		Thread.sleep(2000);
	
		
		
	}
	

}
