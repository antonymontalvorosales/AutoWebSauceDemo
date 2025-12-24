package pages;

import com.microsoft.playwright.Page;

public class CheckoutOnePage {
    
    private Page page;

    // Constructor
    public CheckoutOnePage(Page page) {
        this.page = page;
    }

    // Validar que estamos en la página de checkout step one
    public boolean estaEnCheckoutOne() {
        return page.url().contains("checkout-step-one.html");
    }

    // Completar el formulario de datos
    public void ingresarDatos(String firstName, String lastName, String postalCode) {
        page.fill("#first-name", firstName);
        page.fill("#last-name", lastName);
        page.fill("#postal-code", postalCode);
    }

    // Continuar al siguiente paso
    public void continuar() {
        page.click("#continue");
    }

}
