package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BaiduSearchPage {
    private Page page;

    // 元素定位器
    private Locator searchInput;
    private Locator searchButton;
    private Locator searchResults;

    public BaiduSearchPage(Page page) {
        this.page = page;
        this.searchInput = page.locator("#ti6dpd");
        this.searchButton = page.locator("//*[text()='AI 模式']");
        this.searchResults = page.locator("#content_left");
    }

    public void navigateTo(String url) {
        page.navigate(url, new Page.NavigateOptions().setTimeout(1200_000));
    }

    public void search(String keyword) {
        searchInput.fill(keyword);
        page.keyboard().press("Enter");
    }

    public String getResultsText() {
        return searchResults.innerText();
    }
}