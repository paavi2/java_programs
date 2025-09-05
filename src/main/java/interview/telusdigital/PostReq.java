package interview.telusdigital;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

public class PostReq {


    String reqBody = "{\n" +
            "    \"name\": \"morpheus\",\n" +
            "    \"job\": \"leader\"\n" +
            "}";

    public void validateSchema(){
        Response response = RestAssured.given()
                .baseUri("https://reqres.in/")
                .body(reqBody)
                .when()
                .post( "/api/users");

        ResponsePojo data = response.as(ResponsePojo.class);
        Assert.assertEquals(data.job,"leader","Wrong data");
    }


    public static void main(String[] args) {
        new PostReq().validateSchema();
    }
}
