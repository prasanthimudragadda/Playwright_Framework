package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartTest extends BaseTest {
    @Test(groups = "smoke")
    public void addProductToCart(){
        homePage.searchFor("Thor Hammer");
        assertThat(homePage.getSearchCaption()).containsText("Thor Hammer");
        homePage.clickProduct("Thor Hammer");
        assertThat(productPage.getProductName()).hasText("Thor Hammer");
        productPage.clickAddToCart();
        assertThat(productPage.getCartQuantity()).hasText("1");
    }
}
