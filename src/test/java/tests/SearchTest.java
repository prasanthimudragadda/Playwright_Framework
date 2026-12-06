package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchTest extends BaseTest {

    @Test(groups = "smoke")
    public void searchProductsTest(){
        homePage.searchFor("Pliers");
        assertThat(homePage.getSearchCaption()).containsText("Pliers");
        assertThat(homePage.getProducts()).hasCount(4);
        List<String> names = homePage.getProductNames();
        for(String name: names){
            Assert.assertTrue(name.contains("Pliers"), "wrong product in results: "+name);
        }
    }

}
