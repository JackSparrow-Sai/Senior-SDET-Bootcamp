package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserAPI {

    public static Response getUser(){
        return RestAssured
                .given()
                .baseUri("https://reqres.in")
                .when()
                .get("api/users?page=2");
    }
}
