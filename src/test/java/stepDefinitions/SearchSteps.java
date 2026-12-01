package stepDefinitions;

import driver.PageManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.BaiduSearchPage;

public class SearchSteps {
    private BaiduSearchPage baiduPage;

    public SearchSteps() {
        // 在初始化时绑定当前线程的 Page 到 POM 对象
        this.baiduPage = new BaiduSearchPage(PageManager.getPage());
    }

    @Given("用户打开百度首页")
    public void openBaidu() {
        baiduPage.navigateTo("https://www.baidu.com/");
    }

    @When("用户在搜索框输入 {string}")
    public void inputSearchKeyword(String keyword) {
        baiduPage.search(keyword);
    }

    @Then("搜索结果页面应包含关键字 {string}")
    public void verifySearchResult(String keyword) {
        String resultText = baiduPage.getResultsText();
        Assert.assertTrue("搜索结果中未找到关键字: " + keyword, resultText.contains(keyword));
    }
}