package Page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Terms_ConditionPage {
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"declaration\"]") WebElement review;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[7]/div/button[1]") WebElement submit; 
	
	
	
	
	public  Terms_ConditionPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void last() {
		
		review.click();
		submit.click();
		
		
	}
	
	

}
