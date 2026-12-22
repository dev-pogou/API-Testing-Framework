package api.test;


import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.Log;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests {

    Faker faker;
    User userPayload;

    @BeforeClass
    public void setupData(){
        faker = new Faker();
        userPayload = new User();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5,10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

        Log.info("Test data created successfully");

    }

    @Test(priority = 1)
    public void testPostUser(){

        Log.info("********** Create User Test Started **********");

        System.out.println("===== REQUEST DATA =====");
        System.out.println("User ID: " + userPayload.getId());
        System.out.println("Username: " + userPayload.getUsername());
        System.out.println("First Name: " + userPayload.getFirstname());
        System.out.println("Last Name: " + userPayload.getLastname());
        System.out.println("Email: " + userPayload.getEmail());

        Response res = UserEndpoints.createUser(userPayload);
        Log.info("POST request executed");
        Log.info("Response status code: " +
                res.getStatusCode());

        System.out.println("Response Body: ");
        res.prettyPrint();

        Assert.assertEquals(res.getStatusCode(),200);
    }

    @Test(priority = 2)
    public void testGetUserByUsername(){

        Log.info("********** Get User Test Started **********");

        Response res = UserEndpoints.getUser(this.userPayload.getUsername());
        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(),200);
    }

    @Test(priority = 3)
    public void testUpdateUserByName(){

        Log.info("********** Update User Test Started **********");

        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());

        System.out.println("===== update DATA =====");
        System.out.println("User ID: " + userPayload.getId());
        System.out.println("Username: " + userPayload.getUsername());
        System.out.println("First Name: " + userPayload.getFirstname());
        System.out.println("Last Name: " + userPayload.getLastname());
        System.out.println("Email: " + userPayload.getEmail());

        Response res = UserEndpoints.updateUser(userPayload, this.userPayload.getUsername());

        System.out.println("Status Code: " + res.getStatusCode());

        System.out.println("Response Body: ");
        res.prettyPrint();

        Assert.assertEquals(res.getStatusCode(),200);

        //checking that data after update
        Response resAfterUpdate = UserEndpoints.getUser(this.userPayload.getUsername());
        Assert.assertEquals(resAfterUpdate.getStatusCode(),200);
    }

    @Test(priority = 4)
    public void testDeleteUserByUsername(){

        Log.info("********** Delete User Test Started **********");
        Response res = UserEndpoints.deleteUser(this.userPayload.getUsername());

        Assert.assertEquals(res.getStatusCode(),200);
    }

}
