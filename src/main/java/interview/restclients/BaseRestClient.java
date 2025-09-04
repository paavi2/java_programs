package interview.restclients;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseRestClient {

    public static Response sendGetRequest(String url){
        return RestAssured
                .given()
                .get(url);
    }
}
