package navigation;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class NavigationTest extends BaseTest {

    @Test
    public void testNavigation(){
        homePage.clickDynamicLoadingPage().clickExample1();
        getWindowsManager().goBack();
        getWindowsManager().refreshPage();
        getWindowsManager().goForward();
        getWindowsManager().goTo("https://google.com");

    }

    @Test
    public  void  testSwitchTabs(){
        homePage.clickMultipleWindows().clickHere();
        getWindowsManager().switchToTab("New Window");
    }

    @Test
    public  void testDynamicLinkSwitchTab(){
        WebElement button = homePage.clickDynamicLoadingPage().clickExample2().rightClickLink();
        assertTrue(button.isDisplayed(),"The Button is available");

    }
}
