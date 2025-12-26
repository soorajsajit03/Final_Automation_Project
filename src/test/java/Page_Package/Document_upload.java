package Page_Package;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Document_upload {

    WebDriver driver;

    @FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[5]/div[2]/div[1]/input")
    WebElement resume;

    @FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[5]/div[2]/div[2]/input")
    WebElement photo;

    @FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[5]/div[2]/div[3]/input")
    WebElement id;

    @FindBy(xpath="//*[@id=\"jobSeekerForm\"]/div[5]/div[2]/div[4]/input")
    WebElement quali;

    public Document_upload(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void uploadResume(String path) {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
        resume.sendKeys(path);
    }

    public void uploadPhoto(String path) {
        photo.sendKeys(path);
    }

    public void uploadId(String path) {
        id.sendKeys(path);
    }

    public void uploadQualification(String path) {
        quali.sendKeys(path);
    }
}
