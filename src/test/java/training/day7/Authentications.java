package training.day7;


import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

/*
Authentication- valid or not
Authorization- access

Types of Authentication--
basic
digest
bearer token
preemptive
oauth 1.0,2.0
API key

 */
public class Authentications {

    @Test
    void testBasicAuthentication(){

        given()
                .auth().basic("postman","password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();
    }

    @Test
    void testDigestAuthentication(){

        given()
                .auth().digest("postman","password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();
    }

    @Test
    void testPreemptiveAuthentication(){

        given()
                .auth().preemptive().basic("postman","password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();
    }

    @Test
    void testBearerTokenAuthentication(){
        String bearertoken= "myTestToken123";

        given()
                .header("Authorization","Bearer "+bearertoken)
                .when()
                .get("https://httpbin.org/bearer")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .body("token",equalTo(bearertoken))
                .log().all();
    }

    @Test(enabled = false)
    void testOAuth1Authentication(){
        //syntax for OAUTH 1.0

       given()
               .auth().oauth("consumerKey","consumersecret","accessToken","tokenSecret")
               .when()
                .get("url")
               .then()
                .statusCode(200);
    }

    @Test(enabled = false)
    void testOAuth2Authentication(){
        //syntax for OAUTH 2.0

        given()
                .auth().oauth2("token")
                .when()
                .get("url")
                .then()
                .statusCode(200);
    }

    @Test(enabled = false)
    void testAPIKeyAuthentication1(){
        //syntax -Method 1

        given()
                .queryParam("appid","")   //AppID is API key
                .when()
                .get("url")
                .then()
                .statusCode(200);
    }

    @Test(enabled = false)
    void testAPIKeyAuthentication2(){
        //syntax -Method 2

        given()
                .queryParam("appid","")   //AppID is API key
                .when()
                .get("url")
                .then()
                .statusCode(200);
    }
}
