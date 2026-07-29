package allurereporttests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class SelenideTest extends TestBase{

    @Test
    public void testIssueSearch() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open("https://github.com/anna1-89/qa_guru_module1_registration_form");
        $("#issues-tab").click();
        $(".IssueItem-module__defaultNumberDescription__l_jXa").$(byText("2")).should(Condition.exist);
    }
}
