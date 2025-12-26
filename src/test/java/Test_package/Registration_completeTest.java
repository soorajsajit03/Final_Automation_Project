package Test_package;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base_Package.Base_class;

public class Registration_completeTest extends Base_class {
	
	WebDriver driver;
	
	@Test(priority=1)
	public void final_proof() throws IOException, InterruptedException {
		
		obj5.proof();
		
	}

}
