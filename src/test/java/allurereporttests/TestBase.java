package allurereporttests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import pages.RepositoryMainPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {
    RepositoryMainPage repositoryMainPage = new RepositoryMainPage();

    @BeforeAll
    static void beforeAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://github.com/";

    }

    @AfterEach
    void afterEach() {
        closeWebDriver();
    }
}
