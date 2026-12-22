package training.day5;

import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class FileUploadAndDownload {

    @Test
    void singleFileupload(){

        File myFile=new File("C:\\Users\\mr\\Documents\\QA\\API\\testupload\\singleupload.txt");
        given()
                .multiPart("file",myFile)
                .contentType("multipart/form-data")
                .when()
                .post("https://httpbin.org/post")
                .then()
                .statusCode(200).log().all();
    }

    @Test
    void multiFilesupload(){

        File myFile1=new File("C:\\Users\\mr\\Documents\\QA\\API\\testupload\\singleupload.txt");
        File myFile2=new File("C:\\Users\\mr\\Documents\\QA\\API\\testupload\\multiple.txt");

        given()
                .multiPart("files",myFile1)
                .multiPart("files",myFile2)
                .contentType("multipart/form-data")
                .when()
                .post("https://httpbin.org/post")
                .then()
                .statusCode(200).log().all();
    }

    @Test
    void multiFilesupload2(){
        //this approach wont work for all api's. better to use above one for multiple upload

        File myFile1=new File("C:\\Users\\mr\\Documents\\QA\\API\\testupload\\singleupload.txt");
        File myFile2=new File("C:\\Users\\mr\\Documents\\QA\\API\\testupload\\multiple.txt");

        File filearr[]={myFile1,myFile2};

        given()
                .multiPart("files",filearr)  //array of files is given

                .contentType("multipart/form-data")
                .when()
                .post("https://httpbin.org/post")
                .then()
                .statusCode(200).log().all();
    }

}
