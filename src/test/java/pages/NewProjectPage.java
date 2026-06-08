package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NewProjectPage extends BasePage {

    public static SelenideElement
            btnCreate = $x("//span[text()='Create new project']"),
            nameProjectField = $(byId("project-name")),
            projectCodeField = $(byId("project-code")),
            descriptionProjectField = $(byId("description-area")),
            btnCreateInModal = $x("//button//span[text()='Create project']"),
            titlePage = $x("//h1"),
            tabProjects = $x("//a[@href='/projects']"),
            removeItem = $x("//div[@data-testid='remove']"),
            btnDeleteInModal = $x("//button//span[text()='Delete project']");

    public NewProjectPage createNewProject(String nameProject, String projectCode, String descriptionProject) {
        btnCreate.click();
        nameProjectField.setValue(nameProject);
        projectCodeField.setValue(projectCode);
        descriptionProjectField.setValue(descriptionProject);
        btnCreateInModal.click();
        return this;
    }

    public NewProjectPage verifyCreatedProject(String projectCode) {
        waiter.shouldBe(visible);
        waiter.shouldNotBe(visible);
        titlePage.shouldBe(visible);
        assertTrue(titlePage.getText().contains(projectCode.concat(" repository")),
                """
                        Название проекта не соответствует ожидаемому
                        Ожидаемый: %s
                        Фактический: %s""".formatted(projectCode.concat(" repository"), titlePage.getText()));
        return this;
    }

    public NewProjectPage openListProject() {
        tabProjects.click();
        waiter.shouldBe(disappear);
        assertEquals(titlePage.getText(), "Projects", "Страница Проекты не открыта");
        return this;
    }

    public NewProjectPage deleteProject(String nameProject) {
        getItemByProject(nameProject).shouldBe(visible);
        getBtnDeleteByProject(nameProject).click();
        removeItem.click();
        btnDeleteInModal.click();
        waiter.shouldBe(disappear);
        getItemByProject(nameProject).shouldBe(disappear);
        return this;
    }

    protected SelenideElement getItemByProject(String nameProject) {
        return $x("//a[text()='%s']".formatted(nameProject));
    }

    protected SelenideElement getBtnDeleteByProject(String nameProject) {
        return $x("//a[text()='%s']//ancestor::tr//button[@aria-label='Open action menu']"
                .formatted(nameProject));
    }
}
