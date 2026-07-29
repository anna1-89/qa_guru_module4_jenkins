package allurereporttests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class StepsTest extends TestBase{

    private static final int issueNumber = 2;

    @Test
    public void testLambdaSteps() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        step("Открываем нужный проект в репозитории", () -> {
            open("https://github.com/anna1-89/qa_guru_module1_registration_form");
        });
        step("Переходим на вкладку ISSUE", () -> {
            $("#issues-tab").click();
        });
        step("Проверяем наличие issue с номером " + issueNumber, () -> {
            $(".IssueItem-module__defaultNumberDescription__l_jXa").$(byText("2")).should(Condition.exist);
        });
    }
}
