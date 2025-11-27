package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ContextMenu {
    private WebDriver driver;

    private By hotSpot = By.id("hot-spot");


    public ContextMenu(WebDriver driver){
        this.driver = driver;
    }

    public void  rightClickContextMenu(){
        WebElement box = driver.findElement(hotSpot);
        Actions actions =  new Actions(driver);
        actions.contextClick(box).perform();
    }

    public void alert_clickToConfirm(){
        driver.switchTo().alert().accept();
    }

    public String alert_getText(){
        return  driver.switchTo().alert().getText();
    }


}
