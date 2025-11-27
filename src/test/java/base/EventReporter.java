package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class EventReporter implements WebDriverListener {

    @Override
    public void beforeClick(WebElement element) {
        System.out.println("CLICKING: " + element.getText());
    }

    @Override
    public void afterClick(WebElement element) {
        System.out.println("CLICKED: " + element.getText());
    }

    @Override
    public void beforeFindElement(WebDriver driver, By locator) {
        System.out.println("Finding element: " + locator);
    }

    @Override
    public void afterFindElement(WebDriver driver, By locator, WebElement result) {
        System.out.println("Found element: " + locator);
    }
}
