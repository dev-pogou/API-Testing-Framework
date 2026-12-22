package training.day3;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class HeadersDemo {

    @Test
    void testHeaders(){


        given()
                .when()
                    .get("https://www.google.com/")
                .then()
                    .header("Content-Type","text/html; charset=ISO-8859-1")
                    .header("Content-Encoding","gzip")
                    .header("Server","gws");
    }


    @Test
    void getHeaders(){

        Response res = given()
                .when()
                .get("https://www.google.com/");

        //get single header info
        String header_value = res.getHeader("Content-Type");
        System.out.println("header value-->>"+header_value);

        //get all headers info
        Headers header_values = res.getHeaders();

       for(Header hd:header_values){
           System.out.println("name-  "+hd.getName()+"   value:  "+hd.getValue());
       }
    }
}
