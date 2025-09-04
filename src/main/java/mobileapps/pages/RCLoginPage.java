package mobileapps.pages;

import mobileapps.utils.AppiumHelper;
import org.openqa.selenium.By;

public class RCLoginPage extends AppiumHelper {

    private String WHILE_USING_APP = "//android.widget.Button[@text,'WHILE USING THE APP']";
    private String ALLOW = "//android.widget.Button[@text,'ALLOW']";
    private String username = "//android.widget.EditText[@text,'Enter email address / username']";
    private String password = "apps.rummycircle.com.mobilerummy.stage.onboarding:id/mobileEt";
    private String loginUsingOtherMethods = "apps.rummycircle.com.mobilerummy.stage.onboarding:id/login_methodTV";
    private String loginBtn = "apps.rummycircle.com.mobilerummy.stage.onboarding:id/login_button";
    private String loginWithPasswordLink = "apps.rummycircle.com.mobilerummy.stage.onboarding:id/btn_switch_to_passwordOrOtp";
    private String verifyBtn = "apps.rummycircle.com.mobilerummy.stage.onboarding:id/registerBtn";
    private String hamburger = "apps.rummycircle.com.mobilerummy.stage:id/unitySurfaceView";

    public RCLoginPage allowPermission(){
        clickElement(By.xpath(WHILE_USING_APP));
        clickElement(By.xpath(ALLOW));
        return this;
    }

    public boolean isLoginPageDisplayed(){
        return isElementPresent(By.id(loginUsingOtherMethods),10);
    }

    public RCLoginPage doLogin(String name,String pwd){
        clickElement(By.id(loginUsingOtherMethods));
        sendText(By.xpath(username),name);
        clickElement(By.id(loginBtn));
        clickElement(By.id(loginWithPasswordLink));
        sendText(By.id(password),pwd);
        clickElement(By.id(verifyBtn));
        return this;
    }

    public boolean isLobbyDisplayed(){
        return isElementPresent(By.id(hamburger),10);
    }
}
