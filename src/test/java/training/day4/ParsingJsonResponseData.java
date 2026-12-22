package training.day4;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ParsingJsonResponseData {

    @Test
    void testJsonResponse1(){

        //Approach 1

        given()
                .accept(ContentType.JSON)
                .when()
                .get("https://reqres.in/api/users")
                .then()
                .statusCode(200)
                .body("data[0].last_name", equalTo("Bluth"));
    }

    @Test
    void testJsonResponse2(){

        //Approach 2

        Response res = given()
                .accept(ContentType.JSON)
                .when()
                .get("https://reqres.in/api/users");

        Assert.assertEquals(res.getStatusCode(),200); //validation 1
        Assert.assertEquals(res.getHeader("Content-Type"),"application/json; charset=utf-8"); //validation 2

        String lastName= res.jsonPath().get("data[0].last_name").toString();  //validation 3
        System.out.println(lastName);
        Assert.assertEquals(lastName,"Bluth");
    }

    @Test
    void testJsonResponseBodyData(){

        Response res = given()
                .accept(ContentType.JSON)
                .when()
                .get("https://reqres.in/api/users");

        //using JSONObject class
        JSONObject jo=new JSONObject(res.asString());

        //print all the lastname of the list
        for(int i=0; i<jo.getJSONArray("data").length();i++){
            String lastname = jo.getJSONArray("data").getJSONObject(i).get("last_name").toString();
            System.out.println(lastname);
        }
    }

}
