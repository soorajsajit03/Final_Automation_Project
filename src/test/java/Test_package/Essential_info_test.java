package Test_package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base_Package.Base_class;

public class Essential_info_test extends Base_class {
	
	WebDriver driver;
	
	
	
	@Test(priority=1)
	public void essential() throws InterruptedException {
		
		
		es.location();
		
		
	}
	
	
	


}
 