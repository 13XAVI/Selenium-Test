package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Frames {
    private WebDriver driver;

    private By nestedFrames = By.linkText("Nested Frames");
    private By body = By.tagName("body");

    public Frames(WebDriver driver){
        this.driver = driver;
    }

    public void clickNestedFrames(){
        driver.findElement(nestedFrames).click();
    }

    public void switchToFrameLeft(){
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
    }

    public void switchToMainFrame(){
        driver.switchTo().defaultContent();
    }

    public String getFrameLeftText(){
        switchToFrameLeft();
        String text = driver.findElement(body).getText();
        switchToMainFrame();
        return text;
    }
}
