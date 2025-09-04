package test.mobileapps;

import mobileapps.pages.RCLoginPage;
import mobileapps.utils.AppiumHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RC_LoginTest {

    @Test
    public void verifyLoginPage(){
        RCLoginPage loginPage = new RCLoginPage().allowPermission();
        Assert.assertEquals(loginPage.isLoginPageDisplayed(),true,"Login page didn't load");
        loginPage.doLogin("rummytestuser100@mailinator.com","tester");
        Assert.assertEquals(loginPage.isLobbyDisplayed(),true,"Lobby didn't load");
    }
}
