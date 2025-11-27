package login;


import Pages.LoginPage;
import Pages.SecureAreaPage;
import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;


public class LoginTests extends BaseTest {
    @Test
    public void testSuccessfullyLogin(){
        LoginPage loginPage =  homePage.clickFormAuthentication();
        loginPage.setUsernamefield("tomsmith");
        loginPage.setPasswordfield("SuperSecretPassword!");
        SecureAreaPage secureAreaPage =  loginPage.ClickLoginBtn();
        assertTrue(secureAreaPage.getAlertText().contains("You logged into a secure area!"),"Alert text is incorrect");

    }
}
