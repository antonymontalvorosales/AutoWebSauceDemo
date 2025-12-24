package pages;

import com.microsoft.playwright.Page;
import java.util.List;
import java.util.stream.Collectors;

public class CarritoPage {
    private Page page;

    // Constructor
    public CarritoPage(Page page) {
        this.page = page;
    }

    // Validar que estamos en la página del carrito
    public boolean estaEnCarrito() {
        return page.url().equals("https://www.saucedemo.com/cart.html");
     
    }

    // Obtener lista completa de productos en el carrito
    public List<String> obtenerProductosCarrito() {
        return page.locator(".cart_item .inventory_item_name")
                   .allTextContents()
                   .stream()
                   .collect(Collectors.toList());
    }

    // Ir al checkout desde el carrito
    public void irACheckout() {
        page.click("#checkout");
    }

}
