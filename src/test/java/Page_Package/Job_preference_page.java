package Page_Package;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Job_preference_page {
	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[2]/div[1]/div/select") WebElement ind;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[2]/div[2]/div/input") WebElement sub;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[3]/div[1]/div/input") WebElement pref;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[3]/div[2]/div/input") WebElement pref_loc;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[4]/div[1]/div/select") WebElement exp;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[4]/div[2]/div/select") WebElement emptype;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[5]/div[1]/div/select") WebElement workloc;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[5]/div[2]/div/select") WebElement reloc;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[6]/div/div/select") WebElement avail;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[7]/div[1]/div/textarea") WebElement skills;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[2]/div[7]/div[2]/div/textarea") WebElement lang;
	
	
	
	
	
	
	
	public Job_preference_page(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
		
	}
	
	
	
	public void industry() throws InterruptedException {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		
		Select ob=new Select(ind);
		ob.selectByVisibleText("Information Technology");
		Thread.sleep(2000);
		
		
	}
	
	public void subindustry() {
		
		
		sub.sendKeys("Software Tester");
		
		
	}
	
	public void preferred_role() throws InterruptedException {
		
		
		pref.sendKeys("Software Tester");
		pref_loc.sendKeys("Kochi");
		
		Select ob1=new Select(exp);
		ob1.selectByVisibleText("1-3 Lakhs");
		Thread.sleep(2000);
		
		Select ob2=new Select(emptype);
		ob2.selectByVisibleText("Full-time");
		Thread.sleep(2000);
		
		Select ob3=new Select(workloc);
		ob3.selectByVisibleText("Remote");
		Thread.sleep(2000);
		
		Select ob4=new Select(reloc);
		ob4.selectByVisibleText("Willing to relocate");
		Thread.sleep(2000);
		
		
		
	}
	
	
	public void skill() throws InterruptedException {
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		
		
		
		Select ob5=new Select(avail);
		ob5.selectByVisibleText("Immediately");
		Thread.sleep(2000);
				
		
		skills.sendKeys("Manual Testing,Automation Testing,SQL,JAVA");
		lang.sendKeys("Malayalam,English,Hindi");
		
		
	}
	
	
	
	

	

}
