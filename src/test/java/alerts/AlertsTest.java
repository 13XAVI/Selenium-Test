package alerts;

import base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class AlertsTest extends BaseTest {
    @Test
    public void testAcceptAlert(){
        var alertsPage = homePage.clickJavaScriptAlerts();
        alertsPage.triggerAlert();
        alertsPage.alert_clickToAccept();
        assertEquals(alertsPage.getResult(),"You successfully clicked an alert");
    }

@Test
    public void testGetTextFromAlert(){
        var alertPage = homePage.clickJavaScriptAlerts();
        alertPage.triggerConfirm();
        String text = alertPage.alert_getText();
        alertPage.alert_clickToDismiss();
        assertEquals(text,"I am a JS Confirm","Alert text Incorrect");


}

@Test
    public void testSetInputInAlert(){
    var alertPage = homePage.clickJavaScriptAlerts();
    alertPage.triggerPrompt();
    String textInput = "TAU rocks!";
    alertPage.alert_setInputs(textInput);
    alertPage.alert_clickToAccept();
    assertEquals(alertPage.getResult(),"You entered: "+ textInput,"Results text Incorrect");

}

}
