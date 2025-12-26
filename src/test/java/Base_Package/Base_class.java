package Base_Package;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Page_Package.After_submit;
import Page_Package.Education_details;
import Page_Package.Essential_info_Page;
import Page_Package.Job_preference_page;
import Page_Package.Page_class;
import Page_Package.Personal_infoPage;
import Page_Package.Registration_complete;
import Page_Package.Terms_ConditionPage;

public class Base_class {
    
    public static WebDriver driver;
    public Page_class obj;
    public Essential_info_Page es;
    public Job_preference_page jp;
    public Personal_infoPage obj1;
    public Education_details obj2;
    public Terms_ConditionPage obj3;
    public After_submit obj4;
    public Registration_complete obj5;
    
    
    @BeforeTest
    public void site() {
        
        // ✅ remove 'ChromeDriver' in front, use the class variable
        driver = new ChromeDriver();
        driver.get("https://rtsjobs.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
    }
    
    @BeforeMethod
    public void objectcreation() {
        obj = new Page_class(driver);   // ✅ now driver is NOT null
        es=new Essential_info_Page(driver);
        jp=new Job_preference_page(driver);
        obj1=new Personal_infoPage(driver);
        obj2=new Education_details(driver);
        obj3=new Terms_ConditionPage(driver);
        obj4=new After_submit(driver);
        obj5=new Registration_complete(driver);
    }
}
