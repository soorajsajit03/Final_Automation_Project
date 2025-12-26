package Test_package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base_Package.Base_class;

public class After_submitTest extends Base_class {
	
	
	WebDriver driver;
	
	@Test(priority=1)
	public void closee() {
		obj4.after();
		
		
		
		
	}
	
	@Test(priority=2)
	public void contacts() {
		
		obj4.contact();
		
	}
	
	
	
	

}
