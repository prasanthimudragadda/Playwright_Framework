package pages;

import com.microsoft.playwright.Page;

public class AccountPage {
    private final Page page;

    private final String pageTitle = "[data-test='page-title']";

    public AccountPage(Page page) {
        this.page = page;
    }

    public String getPageTitle() {
        page.waitForURL("**/account");
        return page.locator(pageTitle).textContent();
    }

}
