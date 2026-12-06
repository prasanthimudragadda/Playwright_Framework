package tests;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

public class ApiTest {
    Playwright playwright;
    APIRequestContext request;

    @BeforeClass(alwaysRun = true)
    public void setUp(){
        playwright = Playwright.create();
        request = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(ConfigReader.get("apiUrl")));
    }

    @Test(groups = "smoke")
    public void searchProductApiTest(){
        APIResponse response = request.get("/products/search",
                RequestOptions.create().setQueryParam("q", "Pliers"));
        Assert.assertEquals(response.status(), 200);

        JsonObject body = JsonParser.parseString(response.text()).getAsJsonObject();
        JsonArray products = body.getAsJsonArray("data");
        Assert.assertEquals(products.size(), 4);

        for(JsonElement product: products){
            String name = product.getAsJsonObject().get("name").getAsString();
            Assert.assertTrue(name.contains("Pliers"), "Unexpected product: "+name);
        }
    }

    @Test(groups = "smoke")
    public void loginApiTest(){
        String email = ConfigReader.get("customerEmail");
        String password = ConfigReader.get("customerPassword");
        APIResponse loginResponse = request.post("/users/login", RequestOptions.create()
                        .setData(Map.of("email", email, "password", password)));
        Assert.assertEquals(loginResponse.status(), 200);

        String token = JsonParser.parseString(loginResponse.text())
                .getAsJsonObject().get("access_token").getAsString();
        Assert.assertFalse(token.isEmpty(), "Token should not be Empty");

        APIResponse meResponse = request.get("/users/me",
                RequestOptions.create().setHeader("Authorization", "Bearer "+token));
        Assert.assertEquals(meResponse.status(), 200);

        String returnedEmail = JsonParser.parseString(meResponse.text())
                .getAsJsonObject().get("email").getAsString();
        Assert.assertEquals(returnedEmail, email);

    }

    @Test
    public void inValidLoginApiTest(){
        APIResponse response = request.post("/users/login", RequestOptions.create()
                .setData(Map.of("email", "wrong@example.com", "password", "wrong")));
        Assert.assertEquals(response.status(), 401);

        String error = JsonParser.parseString(response.text())
                .getAsJsonObject().get("error").getAsString();
        Assert.assertEquals(error, "Unauthorized");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(request!=null) request.dispose();
        if(playwright!=null) playwright.close();
    }
}
