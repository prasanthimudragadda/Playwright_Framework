package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import config.ConfigReader;

public class RegisterPage {
    private final Page page;

    private final String firstName = "[data-test='first-name']";
    private final String lastName = "[data-test='last-name']";
    private final String dateOfBirth    = "[data-test='dob']";
    private final String street         = "[data-test='street']";
    private final String postalCode     = "[data-test='postal_code']";
    private final String houseNumber = "[data-test='house_number']";
    private final String city           = "[data-test='city']";
    private final String state          = "[data-test='state']";
    private final String country        = "[data-test='country']";
    private final String phone          = "[data-test='phone']";
    private final String email          = "[data-test='email']";
    private final String password       = "[data-test='password']";
    private final String registerButton = "[data-test='register-submit']";

    public RegisterPage(Page page){
        this.page = page;
    }
    public void open(){
        page.navigate(ConfigReader.get("baseUrl")+"/auth/register");
    }

    public void register(String userEmail, String userPassword){
        page.locator(firstName).fill("Test");
        page.locator(lastName).fill("User");
        page.locator(dateOfBirth).fill("1990-01-20");
        page.locator(street).fill("Test Street");
        page.locator(city).fill("Hyderabad");
        page.locator(state).fill("Telangana");
        page.locator(country).selectOption(new SelectOption().setLabel("India"));
        page.locator(postalCode).fill("500001");
        page.locator(houseNumber).fill("55");
        page.locator(phone).fill("9876543210");
        page.locator(email).fill(userEmail);
        page.locator(password).fill(userPassword);
        page.locator(registerButton).click();

        page.waitForURL("**/auth/login");
    }


}
