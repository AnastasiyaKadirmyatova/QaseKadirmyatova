package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.ProjectRequest;
import models.ProjectResponse;

import static io.restassured.RestAssured.given;

public class ProjectAdapter extends BaseAdapter {

    public static ProjectResponse createProject(ProjectRequest projectRequest) {
        return given()
                .spec(spec)
                .body(gson.toJson(projectRequest))
                .log().all()
                .when()
                .post("/project")
                .then()
                .log().all()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/projectShema.json"))
                .spec(codeSuccess)
                .extract()
                .as(ProjectResponse.class);
    }

    public static void deleteProject(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .delete("/project/{code}")
                .then()
                .log().all()
                .spec(codeSuccess);
    }

    public static void getProjectByCode(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .get("/project/{code}")
                .then()
                .log().all()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/projectShema.json"))
                .spec(codeSuccess);
    }
}
