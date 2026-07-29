package allurereporttests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Step;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class WebStepsTest extends TestBase{

    public static final String issueNumber = "3";

    @Test
    public void testAnnotatedSteps() {
        repositoryMainPage
                .openRepositoryPage()
                .openIssueTab()
                .checkIssue(issueNumber);
    }
}
