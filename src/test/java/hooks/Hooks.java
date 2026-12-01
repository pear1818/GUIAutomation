package hooks;

import com.microsoft.playwright.Page;
import driver.PageManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    private static int stepCounter = 0;

    @BeforeAll
    public static void setUpBrowser() {
        PageManager.initBrowser();
    }

    @Before
    public void setUpPage() {
        PageManager.createPage();
        stepCounter = 0;
    }

    @AfterStep
    public void screenshotAfterStep(Scenario scenario) {
        Page page = PageManager.getPage();

        try {
            if (page == null || page.isClosed()) {
                return;
            }

            stepCounter++;
            String scenarioName = sanitize(scenario.getName());
            String status = scenario.getStatus().name();
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

            String dir = "target/screenshots/" + scenarioName;
            Files.createDirectories(Paths.get(dir));

            String fileName = String.format("%s_%s_%02d_%s.png",
                    scenarioName, timestamp, stepCounter, status);

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(dir, fileName))
                    .setFullPage(true));

            System.out.println("[截图] " + fileName);

        } catch (Exception e) {
            System.out.println("[截图失败] " + e.getMessage());
        }
    }

    @After
    public void tearDownPage(Scenario scenario) {
        PageManager.closePage();
    }

    @AfterAll
    public static void tearDownBrowser() {
        PageManager.closeBrowser();
    }

    private String sanitize(String text) {
        if (text == null) {
            return "unknown";
        }
        return text.replaceAll("[\\\\/:*?\"<>|\\s]+", "_");
    }
}
