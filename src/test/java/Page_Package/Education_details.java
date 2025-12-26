package Page_Package;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Education_details {
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[4]/div[2]/div[1]/div/select") WebElement high;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[4]/div[2]/div[2]/div/input") WebElement FOS;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[4]/div[3]/div[1]/div/input") WebElement YOP;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[4]/div[3]/div[2]/div/input") WebElement cgpa;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[4]/div[4]/div/div/input") WebElement institution;
	
	
	
	public Education_details(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
		
	}
	
	public void education() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		
		Select ed=new Select(high);
		ed.selectByVisibleText("Bachelor's Degree");
		
		FOS.sendKeys("Computer Science");
		YOP.sendKeys("2025");
		cgpa.sendKeys("8.4");
		institution.sendKeys("Jyothi Engineering College");
		
		
	}
	
	
	

}
