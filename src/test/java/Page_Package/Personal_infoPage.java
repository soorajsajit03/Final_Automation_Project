package Page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Personal_infoPage {
	
	WebDriver driver;
	
	
	
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[2]/div[1]/div/input") WebElement fname;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[2]/div[2]/div/input") WebElement mname;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[2]/div[3]/div/input") WebElement lname;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[3]/div[1]/div/input") WebElement dob;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[3]/div[2]/div/select") WebElement gender;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[3]/div[3]/div/input") WebElement mobile;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[4]/div[1]/div/input") WebElement email;
	@FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[3]/div[5]/div/div/textarea") WebElement address;
	




	public Personal_infoPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
		
		
	}
	
	
	
	public void excelvalue(String first,String middle,String last) {
		
		
		fname.sendKeys(first);
		mname.sendKeys(middle);
		lname.sendKeys(last);
		
		
	}
	
	
	
	public void profile() {
		
		dob.sendKeys("22102003");
		
		Select gend=new Select(gender);
		gend.selectByVisibleText("Male");
		
		mobile.sendKeys("7161144234");
		
		email.sendKeys("sosaorsaaasjjit033@gmail.com");
		
		address.sendKeys("Gandhinagar Street Near Devi Temple");
		
		
		
		
		
		
		
		
		
		
		
	}
	
	

}
