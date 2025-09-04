package test.apis;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Random;

public class TestAllHTTPMethods {

    //API end points

    private String BASE_URI = "https://jsonplaceholder.typicode.com";
    private String GET = "/posts/1";
    private String POST = "/posts";
    private String PUT = "/posts/1";
    private String PATCH = "/posts/1";
    private String DELETE = "/posts/1";

    private String post_req_body = "{ \"title\": \"food\", \"body\": \"barn\", \"userId\": 1 }";
    String put_req_body = "{ \"id\": 1, \"title\": \"updated\", \"body\": \"baz\", \"userId\": 1 }";
    String patch_req_body = "{ \"title\": \"patched\" }";

    @Test
    public void verifyGetApi(){
        RestAssured.given()
                .baseUri(BASE_URI)
                .when().log().all()
                .get(GET)
                .then()
                .assertThat()
                .statusCode(200).log().all();
    }

    @Test
    public void verifyPostApi(){
        int userId = new Random().nextInt();
        userId = Math.abs(userId);
        post_req_body = post_req_body.replace("1", String.valueOf(userId));
      RestAssured.given()
              .baseUri(BASE_URI)
              .when().log().all()
              .body(post_req_body)
              .post(POST)
              .then()
              .assertThat()
              .statusCode(200).log().all();
    }

    @Test
    public void verifyPutApi(){
        RestAssured.given()
                .baseUri(BASE_URI)
                .when().log().all()
                .body(put_req_body)
                .put(PUT)
                .then()
                .assertThat()
                .statusCode(200).log().all();
    }

    @Test
    public void verifyDeleteApi(){
        RestAssured.given()
                .baseUri(BASE_URI)
                .when().log().all()
                .delete(DELETE)
                .then()
                .assertThat()
                .statusCode(200).log().all();

    }

    //Get
    //Post
    //Patch
    //Put
    //Delete
    //Authentication
    //Query param
    //Path param
    //Extract Jsonobj
    //Extract jsonarray
    //Jackson for deserialization
    //Json assertion - assertj library
    //With request spec & response spec, filterable request spec
    //Json schema validation
}
