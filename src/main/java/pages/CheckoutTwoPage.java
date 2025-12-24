package pages;

import com.microsoft.playwright.Page;

public class CheckoutTwoPage {
    
    private Page page;

    public CheckoutTwoPage(Page page) {
        this.page = page;
    }

    // Validar que estamos en la página de checkout step two
    public boolean estaEnCheckoutTwo() {
        return page.url().contains("checkout-step-two.html");
    }

    // Confirmar la orden
    public void finalizarCompra() {
        page.click("#finish");
    }


}
