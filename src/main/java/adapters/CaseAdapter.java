package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.CaseRequest;
import models.CaseResponse;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BaseAdapter {

    public static CaseResponse createCase(CaseRequest caseRequest, String codeProject) {
        return given()
                .spec(spec)
                .pathParam("code", codeProject)
                .body(gson.toJson(caseRequest))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .log().all()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/caseSchema.json"))
                .spec(codeSuccess)
                .extract()
                .as(CaseResponse.class);
    }
}
