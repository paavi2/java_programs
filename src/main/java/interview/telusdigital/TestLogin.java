package interview.telusdigital;

import org.testng.annotations.Test;

public class TestLogin {


    @Test( dataProviderClass = DataProviderSample.class, dataProvider = "loginData")
    public void testLogin(String userName, String password){
        System.out.println(userName+password);
    }

}

//https://demo.midtrans.com/ - write automation in selenium playweright

//new XCUITestDriver();
//DesiredCapabilities capabilities = new DesiredCapabilities();
//capabilities.set("autoAcceptAlerts", true);
//capabilities.set("deviceName", "iphone 16");
//capabilities.set("udid","udid_");
//capabilities.set("bundleId","com.rummycircle.com");
//capabilities.set("fullReset",true);
//new XCUITestDriver(new Url("http://127.0.0.1/wd",4723), capabilities);
// driver.findElement(By.name("Allow While Using")).click();
//label - machine
//stages - stage { ---- }
// select Max(Sal) from employee where
// select employee_name from employee where last_name like '%sraj';
// Joins (to revise)
//

