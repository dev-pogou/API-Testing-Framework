package training.day5;


import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class ParsingXMLResponse {

    @Test
    void testXmlResponse1(){

        //Approach 1

        given()
                .when()
                    .get("https://gorest.in/public/v2/users.xml")
                .then()
                    .statusCode(200)
                    .header("Content-Type","application/xml; charset=utf-8")
                    .body("users.user.email[1]",equalTo("priya.mehta@example.com"));
    }

    @Test
    void testXmlResponse2(){

        //Approach 2

        Response res = given()
                .when()
                .get("https://gorest.in/public/v2/users.xml");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.header("Content-Type"),"application/xml; charset=utf-8");

        String email = res.xmlPath().get("users.user.email[1]").toString();
        Assert.assertEquals(email,"priya.mehta@example.com");
    }

    @Test
    void testXmlResponse3(){

        //Approach 3

        Response res = given()
                .when()
                .get("https://gorest.in/public/v2/users.xml");

        XmlPath obj =new XmlPath(res.asString());

        //verify email of the user
        List<String> emails= obj.getList("users.user.email");
        boolean status =false;
        for(String e:emails){
            if(e.equals("priya.mehta@example.com")){
                status=true;
                break;
            }
        }
        Assert.assertEquals(status,true);
    }
}
