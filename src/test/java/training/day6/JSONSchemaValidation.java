package training.day6;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;


//Response validation- data checking
//schema validation- checking type of data

//coverting json into jsonschema--> https://jsonformatter.org/json-to-jsonschema

public class JSONSchemaValidation {

    @Test
    void jsonschemavalidation(){

        given()
                .when()
                .get("http://localhost:3000/students")
                .then()
                .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonschema.json"));
    }

}
