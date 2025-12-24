package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;

    // Localizadores
    private String usernameInput = "#user-name";
    private String passwordInput = "#password";
    private String loginButton = "#login-button";
    private String errorMessage = ".error-message-container";
    private String inventoryList = ".inventory_list";

    // Constructor
    public LoginPage(Page page) {
        this.page = page;
    }

    // Acciones
    public void navigateToLogin() {
        page.navigate("https://www.saucedemo.com/");
    }

    public void enterUsername(String username) {
        page.fill(usernameInput, username);
    }

    public void enterPassword(String password) {
        page.fill(passwordInput, password);
    }

    public void clickLoginButton() {
        page.click(loginButton);
    }

    // Validaciones
    public boolean isInventoryVisible() {
        return page.isVisible(inventoryList);
    }

    public boolean isErrorVisible() {
        return page.isVisible(errorMessage);
    }

    public String getErrorMessage() {
        return page.textContent(errorMessage);
    }

}
