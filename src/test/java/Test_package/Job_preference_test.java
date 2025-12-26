package Test_package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base_Package.Base_class;

public class Job_preference_test extends Base_class {
	
	
	
	WebDriver driver;
	
	@Test(priority=1)
	
	public void industries() throws InterruptedException {
		
		jp.industry();
		jp.subindustry();
	}
	
	@Test(priority=2)
	public void jobpreference() throws InterruptedException {
		
		jp.preferred_role();
		jp.skill();
		
	}
	
	
	
	
	

}
