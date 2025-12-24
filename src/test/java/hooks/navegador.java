package hooks;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class navegador {

    // Objetos principales de Playwright
    public static Playwright playwright;   
    public static Browser browser;         
    public static BrowserContext context;  
    public static Page page;               

    @Before
    public void setUp() {
        // Inicializa Playwright
        playwright = Playwright.create();

        // Lanza el navegador Chromium en modo visible (headless=false)
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        // Crea un nuevo contexto de navegador
        context = browser.newContext();

        // Abre una nueva pestaña (Page) dentro del contexto
        page = context.newPage();
    }

    @After
    public void tearDown() {
        // Cierra el contexto (ventana/pestaña)
        context.close();

        // Cierra el navegador
        browser.close();

        // Cierra Playwright y libera recursos
        playwright.close();
    }

    // Método auxiliar para obtener la página actual
    public static Page getPage() {
        return page;
    }

    
}
