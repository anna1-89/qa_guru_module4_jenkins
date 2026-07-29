package allurereporttests;

import org.junit.jupiter.api.Test;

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
