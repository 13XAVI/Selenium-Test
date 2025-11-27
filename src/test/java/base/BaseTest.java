package base;


import Pages.HomePage;
import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.WindowManager;

import java.io.File;
import java.io.IOException;

public class BaseTest {
    private WebDriver webDriver;
    protected HomePage homePage;


    @BeforeClass
    public void Setup(){
        System.setProperty("webdriver.chrome.driver","resources/chromedriver-win64/chromedriver.exe");
        webDriver =  new ChromeDriver();
        //implicit wait for Time
        //webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        //Wait for page to Load
//        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));
        WebDriverListener listener =  new EventReporter();
        webDriver = new EventFiringDecorator(listener).decorate(new ChromeDriver());


        goHome();
        homePage = new HomePage(webDriver);
    }
    @BeforeMethod
    public void goHome(){
        webDriver.get("https://the-internet.herokuapp.com/");
    }
    @AfterClass
    public  void tearDown(){
        webDriver.quit();
    }

    @AfterMethod
    public void recorFailure(ITestResult testResult) throws IOException {
       if(ITestResult.FAILURE == testResult.getStatus()){
           var camera =  (TakesScreenshot) webDriver;
           File screenshot = camera.getScreenshotAs(OutputType.FILE);
           Files.move(screenshot,new File("resources/screenshot/"+testResult.getName()+".png"));

       }
    }

    public WindowManager getWindowsManager(){
        return new WindowManager(webDriver);
    }

}

