package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
    @Test
    public void registerAndLogin(){
        String email = "user"+System.currentTimeMillis()+"@example.com";
        String password = "Toolshop#2026";

        registerPage.open();
        registerPage.register(email, password);

        loginPage.login(email, password);
        Assert.assertEquals(accountPage.getPageTitle(), "My account");
    }
}
