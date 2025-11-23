package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;



@Listeners(listeners.TestListener.class)

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccessTest() {
        LoginPage login = new LoginPage();
        login.open();
        login.enterUsername("tomsmith");
        login.enterPassword("SuperSecretPassword!");
        login.clickLogin();
        logger.info("Login success test passed");
    }

    @Test
    public void loginFailureTest() {
        LoginPage login = new LoginPage();
        login.open();
        login.enterUsername("wrong");
        login.enterPassword("wrong");
        login.clickLogin();
        
     // FORCE FAILURE HERE
        //Assert.assertTrue(false, "Force test failure screenshot");

     // This will not be executed since we forced failure above    
        Assert.assertTrue(
                login.getErrorMessage().contains("Your username is invalid!"),
                "Error message mismatch"
        );

        //logger.info("Login failure test passed");
        logger.info("Login failure test failed");
    }
}
