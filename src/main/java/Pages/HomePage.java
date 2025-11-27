package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public LoginPage clickFormAuthentication(){
        clickLink("Form Authentication");
        return new LoginPage(driver);
    }

    public DropDownPage clickDropDown(){
        clickLink("Dropdown");
        return new DropDownPage(driver);
    }

    private void clickLink(String linkText){
        driver.findElement(By.linkText(linkText)).click();
    }

    public HoversPage clickHovers(){
        clickLink("Hovers");
        return  new HoversPage(driver);
    }

    public KeyPressesPage clickKeyPresses(){
        clickLink("Key Presses");
        return new KeyPressesPage(driver);
    }

    public  HorizontalSlider clickHorizintalSlier(){
        clickLink("Horizontal Slider");
        return  new HorizontalSlider(driver);
    }

    public AlertsPages clickJavaScriptAlerts(){
        clickLink("JavaScript Alerts");
        return  new AlertsPages(driver);
    }
    public  FileUploadPage clickFileUpload(){
        clickLink("File Upload");
        return new FileUploadPage(driver);
    }

    public ContextMenu clickContextMenu(){
        clickLink("Context Menu");
        return new ContextMenu(driver);
    }

    public WysiwygEditorPage clickWysiwygEditorPage(){
        clickLink("WYSIWYG Editor");
        return new WysiwygEditorPage(driver);
    }

    public Frames clickFrames(){
        clickLink("Frames");
        return  new Frames(driver);
    }

    public DynamicLoadingPage clickDynamicLoadingPage(){
            clickLink("Dynamic Loading");
        return new DynamicLoadingPage(driver);
    }

    public LargeAndDeepDomPage clickLargeAndDeepDom(){
        clickLink("Large & Deep DOM");
        return new LargeAndDeepDomPage(driver);
    }

    public InfiniteScrollPage clickInfiniteScrollPage(){
        clickLink("Infinite Scroll");
        return new InfiniteScrollPage(driver);
    }

    public DropDownLink clickDropDownLink(){
        clickLink("Dropdown");
        return new DropDownLink(driver);
    }

    public MultipleWindowsPage clickMultipleWindows(){
        clickLink("Multiple Windows");
        return  new MultipleWindowsPage(driver);
    }


}
