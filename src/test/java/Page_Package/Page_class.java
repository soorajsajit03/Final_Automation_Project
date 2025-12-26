package Page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_class {
	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"rts-modal\"]/div[3]/div/div[2]/div/a[1]")WebElement career;
	
	@FindBy(xpath="//*[@id=\"jobseeker-modal\"]/div[3]/div/div[2]/div/a[1]")WebElement career1;
	
	
	
	public  Page_class(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	
	public void login() {
		
		career.click();
		career1.click();
		
		
	}
	
	
public String validation() {
		
		return driver.getCurrentUrl();
			
		
	}

}



