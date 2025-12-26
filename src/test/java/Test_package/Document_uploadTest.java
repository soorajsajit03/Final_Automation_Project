package Test_package;

import java.awt.AWTException;

import org.testng.annotations.Test;

import Base_Package.Base_class;
import Page_Package.Document_upload;

public class Document_uploadTest extends Base_class {

    @Test
    public void documentUploadTest() throws AWTException {

        Document_upload doc = new Document_upload(driver);

        doc.uploadResume("C:\\Users\\soora\\Downloads\\sooraj_sajit_resume.pdf");
        doc.uploadPhoto("C:\\Users\\soora\\Downloads\\Sooraj.jpeg");
        doc.uploadId("C:\\Users\\soora\\Downloads\\Sooraj Aadhar Card.pdf");
        doc.uploadQualification("C:\\Users\\soora\\Downloads\\Sooraj 10th Certificate.pdf");
    }
}
