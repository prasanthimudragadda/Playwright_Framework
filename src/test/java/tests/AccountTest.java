package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {
    @Override
    public boolean needsLogin(){
        return true;
    }

    @Test(groups = "smoke")
    public void openAccountWithoutLogin(){
        page.navigate(ConfigReader.get("baseUrl")+"/account");
        Assert.assertEquals(accountPage.getPageTitle(), "My account");
    }
}
