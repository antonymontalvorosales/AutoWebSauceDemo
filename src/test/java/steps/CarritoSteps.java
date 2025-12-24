package steps;

import hooks.navegador;
import pages.CarritoPage;
import pages.InventarioPage;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import static org.junit.Assert.*;

import java.nio.file.Paths;
import java.util.List;

import com.microsoft.playwright.Page;

public class CarritoSteps {
    
private CarritoPage carritoPage;
    private InventarioPage inventarioPage;

    public CarritoSteps() {
        carritoPage = new CarritoPage(navegador.getPage());
        inventarioPage = new InventarioPage(navegador.getPage());
    }

    @And("el usuario ingresa al carrito de compras")
    public void ingresarAlCarrito() {
        // Desde inventario hacemos clic en el ícono del carrito
        inventarioPage.irAlCarrito();

        // Validamos que realmente estamos en la página del carrito
        assertTrue("No estamos en la página del carrito", carritoPage.estaEnCarrito());
    }

    @Then("debería ver los productos listados en el carrito:")
    public void validarProductosEnCarrito(DataTable dataTable) {
        // Lista de productos esperados desde el Feature
        List<String> esperados = dataTable.asList();

        // Ignorar la cabecera "productos"
        if (!esperados.isEmpty() && esperados.get(0).equalsIgnoreCase("producto")) {
        esperados = esperados.subList(1, esperados.size());
        }


        // Lista de productos actuales obtenida de la página
        List<String> actuales = carritoPage.obtenerProductosCarrito();

        // Comparación directa
        assertEquals("Los productos en el carrito no coinciden", esperados, actuales);

        // Captura de pantalla del carrito con productos
        navegador.getPage().screenshot(
            new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/carrito_productos.png"))
        );

    }

    @And("procede al checkout desde el carrito")
    public void procederAlCheckout() {
        // Validamos que estamos en carrito antes de continuar
        assertTrue("No estamos en la página del carrito", carritoPage.estaEnCarrito());

        // Hacemos clic en el botón Checkout
        carritoPage.irACheckout();
    }


}
