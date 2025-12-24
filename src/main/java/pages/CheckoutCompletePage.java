package pages;

import com.microsoft.playwright.Page;

public class CheckoutCompletePage {
    
    private Page page;

    public CheckoutCompletePage(Page page) {
        this.page = page;
    }

    // Validar que estamos en la página de checkout complete
    public boolean estaEnCheckoutComplete() {
        return page.url().contains("checkout-complete.html");
    }

    // Obtener mensaje de confirmación
    public String obtenerMensajeConfirmacion() {
        return page.textContent(".complete-header");
    }

}
