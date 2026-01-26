package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class IssueTests extends TestBase {

    private static final String repos = "java_tests_aos";
    private static final String issue_name = "Test issue";

    @Test
    void issueWithListener() {
        $(".search-input").click();
        $("#query-builder-test").setValue(repos).submit();
        $("[href='/matuation/" + repos + "']").click();
        $("#issues-tab").click();
        $(withText(issue_name)).should(Condition.exist);
    }

    @Test
    void issueWithLambdaStep() {
        step("Открываем начальную страницу", () -> {
        });
        step("Ищем репозиторий в гите", () -> {
            $(".search-input").click();
            $("#query-builder-test").setValue(repos).submit();
        });
        step("Переходим в репозиторий", () -> {
            $("[href='/matuation/" + repos + "']").click();
        });
        step("Переходим в Issues", () -> {
            $("#issues-tab").click();
        });
        step("Ищем issue", () -> {
            $(withText(issue_name)).should(Condition.exist);
        });
    }

    @Test
    void issueWithAnnotationStep() {
        SelenideLogger.addListener("allure", new AllureSelenide());
        WebSteps steps = new WebSteps();

        steps.openMainPage();
        steps.searchForRepository(repos);
        steps.clickOnRepositoryLink(repos);
        steps.openIssuesTab();
        steps.shouldSeeIssueWithNumber(issue_name);
    }
}
