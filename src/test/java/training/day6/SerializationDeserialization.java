package training.day6;

//serialization        pojo---->json
//deserialization      json ---> pojo
//body(json) -----request-------response(json)

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import training.day2.POJO_PostRequest;
import org.testng.annotations.Test;

public class SerializationDeserialization {

    //serialization
    @Test
    void convertPojoToJson() throws JsonProcessingException {

        //POJO Class object
        //created java object using pojo class
        POJO_PostRequest data =new POJO_PostRequest();
        data.setName("scot");
        data.setLocation("France");
        data.setPhone("11223344");
        String[] courseArr={"C","C++"};
        data.setCourses(courseArr);

        //convert java object into json object   ---> serialization
        ObjectMapper obj=new ObjectMapper();
        String jsondata=obj.writerWithDefaultPrettyPrinter().writeValueAsString(data);
        System.out.println(jsondata);
    }

    //Deserialization
    @Test
    void convertJsonToPojo() throws JsonProcessingException {

        //prepare json data
        String jsondata= "{\n" +
                "  \"name\" : \"scot\",\n" +
                "  \"phone\" : \"11223344\",\n" +
                "  \"location\" : \"France\",\n" +
                "  \"courses\" : [ \"C\", \"C++\" ]\n" +
                "}";

        //convert jsondata into pojo object   ---> De-serialization
        ObjectMapper obj=new ObjectMapper();
        POJO_PostRequest pojodata=obj.readValue(jsondata,POJO_PostRequest.class);

        System.out.println(pojodata.getName());
        System.out.println(pojodata.getLocation());
        System.out.println(pojodata.getPhone());
        System.out.println(pojodata.getClass());
        System.out.println(pojodata.getCourses()[0]);
        System.out.println(pojodata.getCourses()[1]);
    }
}
