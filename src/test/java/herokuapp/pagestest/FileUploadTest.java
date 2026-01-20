package herokuapp.pagestest;

import org.testng.annotations.Test;
import herokuapp.basetest.BaseTest;
import herokuapp.pages.FileUploadPage;
import java.io.File;

public class FileUploadTest extends BaseTest {

    @Test
    public void verifyFileUpload() {
        driver.get("https://the-internet.herokuapp.com/upload");
        FileUploadPage page = new FileUploadPage(driver);

        // Use project-relative path
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testfile.txt";

        // Optional: check if file exists before uploading
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("File not found at: " + filePath);
        }

        // Upload the file
        page.uploadFile(filePath);
    }
}
