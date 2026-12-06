package base;

import com.microsoft.playwright.Page;
import config.ConfigReader;
import factory.PlaywrightFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.*;

public class BaseTest {
    protected PlaywrightFactory factory;
    protected Page page;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected AccountPage accountPage;
    protected ProductPage productPage;
    protected RegisterPage registerPage;
    protected static final String AUTH_FILE = "auth/customer.json";


    @BeforeSuite(alwaysRun = true)
    public void createLoginState(){
        PlaywrightFactory loginFactory = new PlaywrightFactory();
        Page loginPageTab = loginFactory.initDriver();
        new HomePage(loginPageTab).clickSignIn();
        new LoginPage(loginPageTab).login(ConfigReader.get("customerEmail"), ConfigReader.get("customerPassword"));
        loginPageTab.waitForURL("**/account");
        loginFactory.saveLoginState(AUTH_FILE);
        loginFactory.closeBrowser();
    }
    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        factory = new PlaywrightFactory();
        if(needsLogin()){
            page = factory.initDriver(AUTH_FILE);
        }else{
            page = factory.initDriver();
        }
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
            System.out.println("Trace saved: "+tracePath);
        }
        else{
            factory.stopTracing(null);
        }
        factory.closeBrowser();
    }

    public Page getPage() {
        return page;
    }

    protected boolean needsLogin(){
        return false;
    }
}
