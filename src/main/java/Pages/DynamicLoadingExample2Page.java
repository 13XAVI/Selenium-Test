package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import utils.WindowManager;

import java.time.Duration;

public class DynamicLoadingExample2Page {
    private WebDriver driver;
    private By startButton = By.cssSelector("#start button");
    private By loadingIndicator =  By.id("loading");
    private  By loadedText = By.id("finish");
    public  DynamicLoadingExample2Page(WebDriver driver){
        this.driver =  driver;
    }

    public void clickStart(){
        driver.findElement(startButton).click();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(loadingIndicator)));


        FluentWait wait = new FluentWait(driver).withTimeout(Duration.ofSeconds(5
        )).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);
        wait.until(ExpectedConditions.presenceOfElementLocated(loadedText));



    }

    public String getLoadedText(){
        return  driver.findElement(loadedText).getText();
    }
    public WebElement getButton(){
        return  driver.findElement(startButton);
    }

    public WebElement rightClickLink(){
        Actions actions =  new Actions(driver);
        actions.contextClick().perform();
        WindowManager windowManager =  new WindowManager(driver);
        windowManager.switchToTab("The Internet");
        return getButton();

    }
}
