package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static allurereporttests.WebStepsTest.issueNumber;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RepositoryMainPage {
    private final String REPO = "https://github.com/anna1-89/qa_guru_module1_registration_form";
    private final SelenideElement issueTab = $("#issues-tab");
    private final SelenideElement issue = $(".IssueItem-module__defaultNumberDescription__l_jXa");

    @Step ("Открываем нужный проект в репозитории")
    public RepositoryMainPage openRepositoryPage() {
        open(REPO);
        return this;
    }

    @Step ("Переходим на вкладку ISSUE")
    public RepositoryMainPage openIssueTab() {
        issueTab.click();
        return this;
    }

    @Step ("Проверяем наличие issue с номером " + issueNumber)
    public RepositoryMainPage checkIssue(String issueN) {
        issue.$(byText(issueN)).should(Condition.exist);
        return this;
    }
}
