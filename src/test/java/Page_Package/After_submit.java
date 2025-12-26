package Page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class After_submit {
	
	WebDriver driver;
	
	
	@FindBy(xpath="/html/body/div[2]/div[2]/a") WebElement returnn;
	@FindBy(xpath="//*[@id=\"rts-modal\"]/div[3]/div/button") WebElement close;
	@FindBy(xpath="//*[@id=\"slide-200-layer-6_7087\"]") WebElement cont;
	
	public  After_submit(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
		
	}
	
	public void after() {
		
		returnn.click();
		close.click();
		
		
		
	}
	
	
	
	public void contact() {
		
		Actions act=new Actions(driver);
		act.moveToElement(cont).perform();
		
		cont.click();
		
		
		
		
	}
	
	
	
	

}
