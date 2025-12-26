package Test_package;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base_Package.Base_class;

public class Test_class extends Base_class {
	
	WebDriver driver;
	
	
	@Test(priority=1)
	
	public void career_page() {
		
		obj.login();
		
		
	}
	
	
	@Test(priority=2)
	
	
	public void url_validate() {
		
		String expected_url="https://rtsjobs.in/js_registration.html";
		String actual_url=obj.validation();
		if(expected_url.equals(actual_url)) {
			
			System.out.println("URL is valid");
			
			
		}
		else {
			
			System.out.println("URL is invalid");
			
			
		}
		
		
		
	}
	
	
	
	

}
