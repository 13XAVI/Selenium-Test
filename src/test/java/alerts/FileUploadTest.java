package alerts;

import base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;


public class FileUploadTest extends BaseTest {
    @Test
    public void testFileUpload(){
        var uploadPage = homePage.clickFileUpload();
        uploadPage.uploadFile("C:/Users/treso/OneDrive/Desktop/TestAutomation/resources/chromedriver-win64/chromedriver.exe");
        assertEquals(uploadPage.getUploadedFiles(),"chromedriver.exe","Upload Fails");
    }
}
