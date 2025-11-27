package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HorizontalSlider {
    private WebDriver driver;
    private By valueRange =  By.id("range");
    private By slider = By.cssSelector("input[type='range']");

    public  HorizontalSlider(WebDriver driver){
        this.driver = driver;
    }
    public void sendKeysToSlider(){
        WebElement sliderElement = driver.findElement(slider);
        for(int i = 0; i<8; i++){
            sliderElement.sendKeys(Keys.ARROW_RIGHT);
        }
    }

    public String getSliderValue() {
        return driver.findElement(valueRange).getText();
    }
}
