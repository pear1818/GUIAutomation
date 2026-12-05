package runners;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "progress",  // 控制台美化输出
                "html:target/cucumber-report.html", // HTML 报告
                "json:target/cucumber.json", // JSON 报告（方便 Jenkins 集成）
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm", // Allure 结果收集
        },
        // 添加这个参数解决中文乱码
        monochrome = true

)
public class TestRunner {
}