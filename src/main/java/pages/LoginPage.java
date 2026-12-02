package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    private final String emailInput = "[data-test='email']";
    private final String passwordInput = "[data-test='password']";
    private final String loginButton = "[data-test='login-submit']";
    private final String errorMessage ="[data-test='login-error']";

    public LoginPage(Page page){
        this.page = page;

    }
    public void login(String email, String password){
        page.locator(emailInput).fill(email);
        page.locator(passwordInput).fill(password);
        page.locator(loginButton).click();
    }

    public String getErrorMessage(){
        return page.locator(errorMessage).textContent();
    }
}
