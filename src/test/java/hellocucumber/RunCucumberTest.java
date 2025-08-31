package hellocucumber;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:hellocucumber",    // carpeta con tus .feature
        glue = "hellocucumber",                  // paquete con tus Steps
        plugin = {"pretty", "summary"}           // salida legible
)
public class RunCucumberTest {}
