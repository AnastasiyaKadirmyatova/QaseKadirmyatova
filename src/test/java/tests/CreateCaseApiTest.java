package tests;

import com.github.javafaker.Faker;
import models.CaseRequest;
import models.CaseResponse;
import org.testng.annotations.Test;

import static adapters.CaseAdapter.createCase;
import static org.testng.Assert.assertTrue;

public class CreateCaseApiTest {

    private final String
            nameCase = Faker.instance().lorem().sentence(10),
            description = Faker.instance().lorem().sentence(100),
            preconditions = Faker.instance().lorem().sentence(50);

    CaseRequest caseRequest = CaseRequest.builder()
            .title(nameCase)
            .description(description)
            .preconditions(preconditions)
            .build();

    @Test
    public void checkCreateCase() {
        final String codeProject = "TP50249";
        CaseResponse rs = createCase(caseRequest, codeProject);
        assertTrue(rs.status);
    }
}
