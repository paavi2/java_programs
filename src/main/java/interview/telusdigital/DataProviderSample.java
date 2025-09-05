package interview.telusdigital;

import org.testng.annotations.DataProvider;

public class DataProviderSample {


    @DataProvider(name = "loginData")
    public Object[][] loginData(){
        return new Object[][]{{"user1","password1"},
                {"user2", "password2"},
                {"user3", "password3"},
                {"user4", "password4"},
                {"user5", "password5"}};
    }



}
