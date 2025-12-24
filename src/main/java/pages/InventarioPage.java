package pages;

import com.microsoft.playwright.Page;

public class InventarioPage {
  
    private Page page;

    // Constructor
    public InventarioPage(Page page) {
        this.page = page;
    }

    // Validar que estamos en la página de inventario
    public boolean estaEnInventario() {
        return page.url().equals("https://www.saucedemo.com/inventory.html");
        
    }

    // Agregar producto al carrito por nombre listado en el Feature
    public void agregarProducto(String nombreProducto) {
        switch (nombreProducto) {
            case "Sauce Labs Backpack":
                page.click("#add-to-cart-sauce-labs-backpack");
                break;
            case "Sauce Labs Bike Light":
                page.click("#add-to-cart-sauce-labs-bike-light");
                break;
            case "Sauce Labs Bolt T-Shirt":
                page.click("#add-to-cart-sauce-labs-bolt-t-shirt");
                break;
            case "Sauce Labs Fleece Jacket":
                page.click("#add-to-cart-sauce-labs-fleece-jacket");
                break;
            // Si añadimos un producto fuera de este listado, lanzar excepción
            default:
                throw new IllegalArgumentException("Producto no mapeado: " + nombreProducto);
        }
    }

    // Obtener la cantidad de productos que se muestra en el ícono del carrito
    public String obtenerCantidadCarrito() {
        return page.textContent(".shopping_cart_badge");
    }

    // Ir al carrito
    public void irAlCarrito() {
        page.click(".shopping_cart_link");
    }
}
