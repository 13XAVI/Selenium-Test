package base;


import Pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.WindowManager;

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

    public WindowManager getWindowsManager(){
        return new WindowManager(webDriver);
    }

}

