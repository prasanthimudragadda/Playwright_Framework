package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductPage {
    private final Page page;

    private final String productName     = "[data-test='product-name']";
    private final String addToCartButton = "[data-test='add-to-cart']";
    private final String cartQuantity    = "[data-test='cart-quantity']";

    public ProductPage(Page page) {
        this.page = page;
    }
    public Locator getProductName(){
       return page.locator(productName);
    }
    public void clickAddToCart(){
        page.locator(addToCartButton).click();

    }
    public Locator getCartQuantity(){
        return page.locator(cartQuantity);

    }
}
