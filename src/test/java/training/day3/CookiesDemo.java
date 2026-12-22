package training.day3;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class CookiesDemo {

    @Test
    void testCookies(){


        given()
                .when()
                    .get("https://www.google.com/")
                .then()
                    .cookie("AEC","Aaa9EJrYyMFiA4Qezpxx5UjIpVZYznatQH4wr99A1nyvbkY1813xgds7znQ")
                .log().all();
    }

    @Test
    void getCookiesInfo(){

        Response res = given()
                .when()
                .get("https://www.google.com/");

        //get single cookie info
        String cookie_value = res.getCookie("AEC");
        System.out.println("cookie value-->>"+cookie_value);

        //get all cookies info
        Map<String,String> cookie_values = res.getCookies();

        for(Map.Entry e:cookie_values.entrySet()){
            System.out.println("Key-->>"+e.getKey()+"   value-->>  "+e.getValue());
        }
    }
}
