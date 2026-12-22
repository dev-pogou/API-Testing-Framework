package training.day1;

/*
gerkin language is used in rest assured - by default these BDD style is available in rest assured

given()
-all pre-requisites are given here. Before sending the request, what all are required are given here.
    content type, set cookies, add auth, add param, set headers imfo etc...

when()
-request types are specified here
    get, post, put, delete etc...

then()
-all the validations are done here

static imports of Rest Assured
io.restassured.RestAssured.*
io.restassured.matcher.RestAssuredMatchers.*
org.hamcrest.Matchers.*

 */

import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class HTTPRequests {
    int id;

    @Test(priority = 1)
    void getUsers(){

        given()
                .when()
                     .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
                .body("page",equalTo(2))
                .log().all();
    }

    @Test(priority = 2)
    void createUser(){

        HashMap map =  new HashMap();
        map.put("name","pooja");
        map.put("job","software engineer");


        id = given()
                    .contentType("application/json")
                    .body(map)
                .when()
                    .post("https://reqres.in/api/users")
                .jsonPath().getInt("id");
//                .then()
//                .statusCode(201)
//                .log().all();
    }

    @Test(priority = 3, dependsOnMethods = "createUser")
    void updateUser(){

        HashMap map =  new HashMap();
        map.put("name","pooja");
        map.put("job","Painter");


        given()
                .contentType("application/json")
                .body(map)
                .when()
                .put("https://reqres.in/api/users/"+id)
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test(priority = 4)
    void deleteUser(){
        given()
                .when()
                .delete("https://reqres.in/api/users/"+id)
                .then()
                .statusCode(204)
                .log().all();
    }
}
