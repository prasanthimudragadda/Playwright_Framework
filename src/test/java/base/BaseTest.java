package base;

import com.microsoft.playwright.Page;
import factory.PlaywrightFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;

public class BaseTest {
    protected PlaywrightFactory factory;
    protected Page page;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected AccountPage accountPage;
    protected ProductPage productPage;
    protected RegisterPage registerPage;

    @BeforeMethod
    public void setUp(){
        factory = new PlaywrightFactory();
        page = factory.initDriver();
        homePage = new HomePage(page);
        loginPage = new LoginPage(page);
        accountPage = new AccountPage(page);
        productPage = new ProductPage(page);
        registerPage = new RegisterPage(page);

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result){
        if(result.getStatus()==ITestResult.FAILURE){
            String tracePath = "traces/"+result.getName()+"-"+System.currentTimeMillis()+".zip";
            factory.stopTracing(tracePath);
            System.out.println("Trace saved"+tracePath);
        }
        else{
            factory.stopTracing(null);
        }
        factory.closeBrowser();
    }

    public Page getPage() {
        return page;
    }
}
