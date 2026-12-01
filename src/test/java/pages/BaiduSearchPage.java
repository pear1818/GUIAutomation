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
        this.searchInput = page.locator("#chat-textarea");
        this.searchButton = page.locator("#chat-submit-button");
        this.searchResults = page.locator("#content_left");
    }

    public void navigateTo(String url) {
        page.navigate(url);
    }

    public void search(String keyword) {
        searchInput.fill(keyword);
        searchButton.click();
    }

    public String getResultsText() {
        return searchResults.innerText();
    }
}