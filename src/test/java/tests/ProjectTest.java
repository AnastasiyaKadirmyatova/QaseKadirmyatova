package tests;

import com.github.javafaker.Faker;
import io.qameta.allure.*;
import org.testng.annotations.Test;


public class ProjectTest extends BaseTest {

    private final String
            nameProject = "Test".concat(Faker.instance().number().digits(3)),
            projectCode = "TP".concat(Faker.instance().number().digits(5)),
            descriptionProject = Faker.instance().lorem().sentence(50);

    @Test(testName = "Создание проекта")
    @Description("Создание и проверка открытия нового проекта")
    public void checkCreateProject() {
        loginPage.authorization(user, password);
        projectPage
                .createNewProject(nameProject, projectCode, descriptionProject)
                .verifyCreatedProject(projectCode);
    }

    @Test(testName = "Удаление проекта")
    @Description("Создание и удаление созданного проекта")
    public void checkDeleteProject() {
        loginPage.authorization(user, password);
        projectPage
                .createNewProject(nameProject, projectCode, descriptionProject)
                .verifyCreatedProject(projectCode)
                .openListProject()
                .deleteProject(nameProject);
    }
}
