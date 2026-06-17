package adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import utils.PropertyReader;

public class BaseAdapter {

    protected static final String token = System.getProperty("token", PropertyReader.getProperty("token"));

    public static Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation() //исключает поля без аннотации Expose
            .setPrettyPrinting() //Для красивого представления json
            .setVersion(1.0) //для разметки в Models аннотацией @Since
            .create();

    public static RequestSpecification spec = new RequestSpecBuilder()
            .setContentType(ContentType.JSON)
            .setBaseUri("https://api.qase.io")
            .setBasePath("/v1")
            .addHeader("Token", token)
            .build();

    public static ResponseSpecification codeSuccess = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .build();
}
