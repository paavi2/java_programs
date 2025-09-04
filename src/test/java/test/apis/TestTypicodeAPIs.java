package test.apis;

import com.github.javafaker.Faker;
import interview.restclients.BaseRestClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TestTypicodeAPIs {

    String baseUri = "https://jsonplaceholder.typicode.com";

    @Test
    public void validateGetUsersAPI(){
        Response response = BaseRestClient.sendGetRequest(baseUri+"/users");
        Assert.assertEquals(response.getStatusCode(),200,"Status code mismatch");
        JsonPath jsonPath = response.jsonPath();
        Map<String, String> map = jsonPath.getMap("[0]");
        Assert.assertEquals(map.get("id"),1,"ID value mismatch");
        Assert.assertEquals(map.get("username"),"Bret","username mismatch mismatch");
        Faker faker = new Faker();
        System.out.println("Address => "+faker.address().fullAddress());
        System.out.println("Mobile => "+faker.phoneNumber().phoneNumber());
        System.out.println("Id => "+faker.idNumber().valid());
        System.out.println("Name => "+faker.name().name());
    }

    @Test
    public void temp(){
        Assert.assertTrue(false,"Failing purposefully");
    }
}
