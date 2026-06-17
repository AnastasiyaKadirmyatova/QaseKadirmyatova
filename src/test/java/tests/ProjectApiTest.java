package tests;

import com.github.javafaker.Faker;
import models.ProjectRequest;
import models.ProjectResponse;
import org.testng.annotations.Test;

import static adapters.ProjectAdapter.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectApiTest {

    private final String
            nameProject = "Test".concat(Faker.instance().number().digits(3)),
            projectCode = "TP".concat(Faker.instance().number().digits(5)),
            descriptionProject = Faker.instance().lorem().sentence(50),
            access = "all",
            group = "test";

    ProjectRequest project = ProjectRequest.builder()
            .title(nameProject)
            .code(projectCode)
            .description(descriptionProject)
            .access(access)
            .group(group)
            .build();

    @Test
    public void checkCreateProject() {
        ProjectResponse rs = createProject(project);
        assertTrue(rs.status);
        assertEquals(rs.result.code, projectCode);
        getProjectByCode(projectCode);
        deleteProject(projectCode);
    }
}
