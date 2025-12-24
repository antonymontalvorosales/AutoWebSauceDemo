package steps;

import hooks.navegador;
import pages.InventarioPage;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import static org.junit.Assert.*;

import java.nio.file.Paths;
import java.util.List;

import com.microsoft.playwright.Page;

public class InventarioSteps {
    
    private InventarioPage inventarioPage;

    public InventarioSteps() {
        inventarioPage = new InventarioPage(navegador.getPage());
    }

    @When("agrega los siguientes productos al carrito:")
    public void agregarProductosAlCarrito(DataTable dataTable) {
        // Validar que estamos en la página de inventario antes de interactuar
        assertTrue("No estamos en la página de inventario", inventarioPage.estaEnInventario());

        List<String> productos = dataTable.asList();
        for (String producto : productos) {
        if (!producto.equalsIgnoreCase("producto")) { // ignorar cabecera
        inventarioPage.agregarProducto(producto);
        }
        }

    }

    @Then("el carrito debería mostrar la {int} de productos agregados")
    public void validarCantidadProductos(int cantidad) {
        String badge = inventarioPage.obtenerCantidadCarrito();
        assertEquals("La cantidad en el carrito no coincide",
                     String.valueOf(cantidad), badge);
        // Captura de pantalla del carrito badge
        navegador.getPage().screenshot(
            new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/carrito_badge.png"))
        );

    }

    
}
