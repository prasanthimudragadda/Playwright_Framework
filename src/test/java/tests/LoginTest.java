package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    public void validLoginTest() {
        homePage.clickSignIn();
        loginPage.login(ConfigReader.get("customerEmail"), ConfigReader.get("customerPassword"));
        Assert.assertEquals(accountPage.getPageTitle(), "My account");
    }

    @DataProvider(name="inValidLoginData")
    public Object[][] inValidLoginData(){
        return new Object[][]{
                {"wrong@example.com", "wrongPassword"},
                {"nothing@example.com","nothing"},
                {"nobody@example.com","nobody"}
        };
    }
    @Test(dataProvider = "inValidLoginData")
    public void inValidLoginTest(String email, String password) {
        homePage.clickSignIn();
        loginPage.login(email, password);
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid email or password");

    }
}


