package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WysiwygEditorPage {
    private WebDriver driver;
    private String editorIframeId = "mce_0_ifr";
    private By textArea = By.id("tinymce");

    private  By decreaseIndentButton = By.cssSelector("#mceu_12 button");
    public WysiwygEditorPage(WebDriver driver){
        this.driver =  driver;
    }

    public void clearTextArea(){
        switchToTextEditArea();
        driver.findElement(textArea).clear();
        switchToMainArea();
    }
    public void setTextArea(String text){
        switchToTextEditArea();
        driver.findElement(textArea).sendKeys(text) ;
        switchToMainArea();
    }
    public void switchToTextEditArea(){
        driver.switchTo().frame(editorIframeId);
    }

    public String getTextFromEditor(){
        switchToTextEditArea();
        String text = driver.findElement(textArea).getText();
        return  text;
    }

    public void decreaseIndent(){
        driver.findElement(decreaseIndentButton).click();
    }

    public void switchToMainArea(){
        driver.switchTo().parentFrame();
    }




}
