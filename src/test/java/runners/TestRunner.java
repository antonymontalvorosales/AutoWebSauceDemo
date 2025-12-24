package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",   // carpeta de los feature
    glue = {"steps", "hooks"},        // paquetes con los Steps y Hooks
    plugin = {"pretty", "html:target/cucumber-report.html"} // reportes
)

public class TestRunner {
    
}
