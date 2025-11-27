package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownLink {
    private WebDriver driver;
    private By dropdownOption = By.id("dropdown");

    public DropDownLink(WebDriver driver){
        this.driver = driver;
    }



    public  void  setDropdownAttribute(){
        WebElement droptdown = driver.findElement(dropdownOption);
        String script =  "arguments[0].setAttribute('multiple','')";
        ((JavascriptExecutor) driver).executeScript(script,droptdown) ;
    }

    public void selectOptions(){
        WebElement dropdown = driver.findElement(dropdownOption);
        Select select = new Select(dropdown);
        select.selectByVisibleText("Option 1");
        select.selectByVisibleText("Option 2");
    }

    public boolean areTwoOptionSelected(){
        WebElement dropDown = driver.findElement(dropdownOption);
        Select select = new Select(dropDown);
        return  select.getAllSelectedOptions().size() == 2;
    }
}
