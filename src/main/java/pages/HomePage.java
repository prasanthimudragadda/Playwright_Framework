package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class HomePage {
    private Page page;

    private final String signInButton = "[data-test='nav-sign-in']";
    private final String searchInput = "[data-test='search-query']";
    private final String searchButton  = "[data-test='search-submit']";
    private final String searchCaption = "[data-test='search-caption']";
    private final String productNames  = "[data-test='product-name']";

    public HomePage(Page page){
        this.page = page;
    }

    public void clickSignIn(){
        page.locator(signInButton).click();
    }
    public void searchFor(String productName){
        page.locator(productNames).first().waitFor();
        page.locator(searchInput).fill(productName);
        page.locator(searchButton).click();
    }

    public Locator getSearchCaption(){
       return page.locator(searchCaption);
    }
    public List<String> getProductNames(){
        page.locator(productNames).first().waitFor();
        return page.locator(productNames).allTextContents();
    }
    public void clickProduct(String name){
        page.locator(productNames).filter(new Locator.FilterOptions().setHasText(name)).first().click();

    }
    public Locator getProducts(){
        return page.locator(productNames);
    }
}
