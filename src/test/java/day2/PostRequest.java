package day2;

/*
creating POST request payloads in multiple ways-->
how many ways can we create request body:
1.Post request body using hashmap
2.Post request body using org.json
3.Post request body using pojo (plain old java object)
4.Post request body  using external json files

 */

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PostRequest {
    String id;

    //1. using HashMap
    @Test(priority = 1, enabled = false)
    void testPostUsingHashMap(){

        HashMap hm = new HashMap();
        hm.put("name","scot");
        hm.put("location","France");
        hm.put("phone","11223344");

        String courseArr[] = {"C","C++"};
        hm.put("courses",courseArr);

        id = given()
                    .contentType("application/json")
                    .body(hm)
                .when()
                    .post("http://localhost:3000/students")
                .then()
                    .statusCode(201)
                    .body("name",equalTo("scot"))
                    .body("location",equalTo("France"))
                    .body("phone",equalTo("11223344"))
                    .body("courses[0]",equalTo("C"))
                    .body("courses[1]",equalTo("C++"))
                    .header("Content-Type","application/json")
                    .extract().path("id").toString();
    }

    @Test(priority = 2)
    void deleteUser(){
        given()
                .when()
                .delete("http://localhost:3000/students/"+id)
                .then()
                .statusCode(200);
    }

    //2. using org.json library
    @Test(priority = 1,enabled = false)
    void testPostUsingOrgJson(){

        JSONObject data =new JSONObject();
        data.put("name","scot");
        data.put("location","France");
        data.put("phone","11223344");
        String courseArr[] = {"C","C++"};
        data.put("courses",courseArr);

        id = given()
                    .contentType("application/json")
                    .body(data.toString())
                .when()
                    .post("http://localhost:3000/students")
                .then()
                    .statusCode(201)
                    .body("name",equalTo("scot"))
                    .body("location",equalTo("France"))
                    .body("phone",equalTo("11223344"))
                    .body("courses[0]",equalTo("C"))
                    .body("courses[1]",equalTo("C++"))
                    .header("Content-Type","application/json")
                    .extract().path("id").toString();
    }

    //3. using POJO
    @Test(priority = 1,enabled = false)
    void testPostUsingPOJO(){

        POJO_PostRequest data =new POJO_PostRequest();
        data.setName("scot");
        data.setLocation("France");
        data.setPhone("11223344");
        String[] courseArr={"C","C++"};
        data.setCourses(courseArr);

        id = given()
                    .contentType("application/json")
                    .body(data)
                .when()
                    .post("http://localhost:3000/students")
                .then()
                    .statusCode(201)
                    .body("name",equalTo("scot"))
                    .body("location",equalTo("France"))
                    .body("phone",equalTo("11223344"))
                    .body("courses[0]",equalTo("C"))
                    .body("courses[1]",equalTo("C++"))
                    .header("Content-Type","application/json")
                    .extract().path("id").toString();
    }


    //4. using external json file
    @Test(priority = 1)
    void testPostUsingExternalJsonFile() throws FileNotFoundException {

            File f=new File(".\\body.json");
            FileReader fr = new FileReader(f);
            JSONTokener jt = new JSONTokener(fr);
            JSONObject data = new JSONObject(jt);

            id = given()
                        .contentType("application/json")
                        .body(data.toString())
                    .when()
                        .post("http://localhost:3000/students")
                    .then()
                        .statusCode(201)
                        .body("name",equalTo("scot"))
                        .body("location",equalTo("India"))
                        .body("phone",equalTo("11223344"))
                        .body("courses[0]",equalTo("C"))
                        .body("courses[1]",equalTo("C++"))
                        .header("Content-Type","application/json")
                        .extract().path("id").toString();
    }
}
